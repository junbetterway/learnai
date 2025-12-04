package com.junbetterway.learnai.chat.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.Map;

/**
 * @author junbetterway
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
public abstract class BaseModel {

    private String id;
    private Long createdAt;
    private Map<String, String> custom;
    private String idempotencyKey;

}
