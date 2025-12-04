package com.junbetterway.learnai.chat;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.junbetterway.learnai.config.properties.ChatProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.HexFormat;
import java.util.Optional;

/**
 * @author junbetterway
 */
@Service
@RequiredArgsConstructor
public class ChatAuthenticationService {

    private static final String MAC_ALGORITHM = "HmacSHA256";
    private static final String TIMESTAMPED_PAYLOAD_FORMAT = "%d.%s";

    private final ChatProperties chatProperties;

    public boolean isAuthenticated(String payload, String signature, Long timestamp) {
        String timestampedPayload = String.format(TIMESTAMPED_PAYLOAD_FORMAT, timestamp, payload);

        try {
            String signedPayload = encode(timestampedPayload, chatProperties.getAppSecretKey());
            return Optional.ofNullable(signature)
                    .map(sign -> sign.equals(signedPayload))
                    .orElse(false);
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            return false;
        }
    }

    public String getAppId() {
        return chatProperties.getAppId();
    }

    public String generateToken() {
        Algorithm algorithm = Algorithm.HMAC256(chatProperties.getAppSecretKey());
        LocalDateTime issuedLocalDateTime = LocalDateTime.now(ZoneOffset.UTC);
        LocalDateTime expiryLocalDateTime = issuedLocalDateTime.plusHours(1);

        return JWT.create()
                .withClaim("tokenType", "app")
                .withIssuer(chatProperties.getAppId())
                .withIssuedAt(Date.from(issuedLocalDateTime.toInstant(ZoneOffset.UTC)))
                .withExpiresAt(Date.from(expiryLocalDateTime.toInstant(ZoneOffset.UTC)))
                .sign(algorithm);
    }

    private static String encode(String payload, String secretKey) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance(MAC_ALGORITHM);
        mac.init(new SecretKeySpec(secretKey.getBytes(StandardCharsets.UTF_8), MAC_ALGORITHM));
        byte[] hash = mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));
        return HexFormat.of().withUpperCase().formatHex(hash);
    }

}
