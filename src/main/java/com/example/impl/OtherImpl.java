package com.example.impl;

import com.example.interfaces.SomeInterface;

/**
 * Вторая реализация интерфейса {@link SomeInterface}.
 * Выводит символ 'B'.
 */
public class OtherImpl implements SomeInterface {
    /**
     * Выполняет действие путем вывода символа 'B' в консоль.
     */
    @Override
    public void doSomething() {
        System.out.print("B");
    }
}
