package com.example.bean;

import com.example.annotation.AutoInjectable;
import com.example.interfaces.SomeInterface;
import com.example.interfaces.SomeOtherInterface;

/**
 * Класс-бин, в который будут внедряться зависимости.
 *
 * <p>Поля, помеченные аннотацией {@link AutoInjectable}, будут автоматически
 * инициализированы инжектором.</p>
 */
public class SomeBean {
    /**
     * Первая зависимость (интерфейс SomeInterface).
     */
    @AutoInjectable
    private SomeInterface field1;

    /**
     * Вторая зависимость (интерфейс SomeOtherInterface).
     */
    @AutoInjectable
    private SomeOtherInterface field2;

    /**
     * Выполняет действия с внедренными зависимостями.
     */
    public void foo() {
        if (field1 != null) {
            field1.doSomething();
        }
        if (field2 != null) {
            field2.doSomeOther();
        }
    }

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
