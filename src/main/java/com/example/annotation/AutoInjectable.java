package com.example.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация-маркер для полей, в которые необходимо внедрить зависимость.
 * Должна применяться к полям класса.
 *
 * <p>Пример использования:</p>
 * <pre>
 *     public class MyBean {
 *         &#64;AutoInjectable
 *         private SomeInterface dependency;
 *     }
 * </pre>
 */
@Retention(RetentionPolicy.RUNTIME) // Аннотация должна быть доступна во время выполнения (через Reflection)
@Target(ElementType.FIELD)          // Аннотацию можно ставить только над полями
public @interface AutoInjectable {
}
