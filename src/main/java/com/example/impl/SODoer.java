package com.example.impl;

import com.example.interfaces.SomeOtherInterface;

/**
 * Реализация интерфейса {@link SomeOtherInterface}.
 * Выводит символ 'C'.
 */
public class SODoer implements SomeOtherInterface {
    /**
     * Выполняет действие путем вывода символа 'C' в консоль.
     */
    @Override
    public void doSomeOther() {
        System.out.print("C");
    }
}
