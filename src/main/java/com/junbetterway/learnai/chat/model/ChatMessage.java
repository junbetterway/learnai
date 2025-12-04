package com.junbetterway.learnai.chat.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.experimental.UtilityClass;

/**
 * @author junbetterway
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = false)
public class ChatMessage extends BaseModel {

    private String conversationId;
    private String text;
    private String type;
    private String senderId;
    // other fields here...

    @UtilityClass
    public class Type {
        public static final String SYSTEM = "SystemMessage";
        public static final String USER = "UserMessage";
    }

}
