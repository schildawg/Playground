package org.schildawg.nlp;

import java.lang.annotation.*;

@Inherited
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Noun {
    String name();                     // e.g., "key"
    String[] adjectives() default {};  // e.g., {"golden", "rusty"}
}
