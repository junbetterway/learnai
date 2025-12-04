package com.junbetterway.learnai.vector.model;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Associates a domain entity with a vector collection in the vector database.
 *
 * @author junbetterway
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface VectorCollection {

    /**
     * Returns the name of the vector collection for this entity.
     */
    String value();

}
