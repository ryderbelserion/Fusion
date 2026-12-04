package com.ryderbelserion.fusion.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Repository {

    String format() default "{group}/{artifact}/{version}/{artifact}-{version}.{extension}";

    String cache() default "repositories.json";

    String name() default "";

    String url() default "";

}