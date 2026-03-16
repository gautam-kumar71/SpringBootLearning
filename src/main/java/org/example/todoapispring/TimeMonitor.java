package org.example.todoapispring;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

//creating our own custom annotation

/**
 * @Target : it tells where the target should be
 */
@Target(ElementType.METHOD)

/**
 * @Retention: it tells that when the annotation will be used, like during at the time of runtime or during the class time
 */
@Retention(RetentionPolicy.RUNTIME)
/**
 * @interface: it defines our own custom annotation
 */
public @interface TimeMonitor {
}
