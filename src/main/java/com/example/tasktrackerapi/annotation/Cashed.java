package com.example.tasktrackerapi.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Cashed {
    /**
     * Время жизни кэша в секундах
     */
    int ttl() default 60;
}
