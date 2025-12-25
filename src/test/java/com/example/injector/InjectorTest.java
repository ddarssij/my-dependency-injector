package com.example.injector;

import com.example.annotation.AutoInjectable;
import com.example.interfaces.SomeInterface;
import com.example.interfaces.SomeOtherInterface;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit тесты для класса {@link Injector}.
 */
class InjectorTest {

    private Injector injector;

    /**
     * Тестовый класс бина для проверки внедрения зависимостей.
     */
    static class TestBean {
        @AutoInjectable
        private SomeInterface field1;

        @AutoInjectable
        private SomeOtherInterface field2;

        /**
         * Возвращает первую зависимость.
         *
         * @return экземпляр SomeInterface
         */
        public SomeInterface getField1() {
            return field1;
        }

        /**
         * Возвращает вторую зависимость.
         *
         * @return экземпляр SomeOtherInterface
         */
        public SomeOtherInterface getField2() {
            return field2;
        }
    }

    /**
     * Инициализация перед каждым тестом.
     */
    @BeforeEach
    void setUp() {
        injector = new Injector();
    }

    /**
     * Тест проверяет, что поля успешно инициализируются (не равны null).
     */
    @Test
    void testInjection() {
        TestBean bean = injector.inject(new TestBean());

        // Проверяем, что поля не null (внедрение произошло)
        Assertions.assertNotNull(bean.getField1(), "Field1 should be initialized");
        Assertions.assertNotNull(bean.getField2(), "Field2 should be initialized");
    }

    /**
     * Тест проверяет, что внедрены правильные типы реализаций на основе config.properties.
     */
    @Test
    void testInjectionTypes() {
        TestBean bean = injector.inject(new TestBean());

        // Проверяем типы внедренных объектов (на основе config.properties)
        Assertions.assertEquals("com.example.impl.SomeImpl",
                bean.getField1().getClass().getName(),
                "Field1 should contain SomeImpl instance");

        Assertions.assertEquals("com.example.impl.SODoer",
                bean.getField2().getClass().getName(),
                "Field2 should contain SODoer instance");
    }

    /**
     * Тест проверяет работу методов внедренных зависимостей.
     */
    @Test
    void testInjectedDependencies() {
        TestBean bean = injector.inject(new TestBean());

        // Проверяем, что методы работают без ошибок
        Assertions.assertDoesNotThrow(() -> bean.getField1().doSomething());
        Assertions.assertDoesNotThrow(() -> bean.getField2().doSomeOther());
    }

    /**
     * Тест проверяет выброс исключения при попытке внедрения null.
     */
    @Test
    void testNullObjectInjection() {
        Assertions.assertThrows(NullPointerException.class, () -> injector.inject(null),
                "Injector should throw NullPointerException for null object");
    }
}
