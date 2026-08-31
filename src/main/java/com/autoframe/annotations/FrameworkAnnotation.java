package com.autoframe.annotations;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface FrameworkAnnotation {

    String[] author();

    String category() default "Regression";

    /**
     * P1 = blocker, P2 = high, P3 = medium, P4 = low
     */
    String priority() default "P2";

    String[] tags() default {};
}
