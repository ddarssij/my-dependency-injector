package com.example.impl;

import com.example.interfaces.SomeInterface;

/**
 * Первая реализация интерфейса {@link SomeInterface}.
 * Выводит символ 'A'.
 */
public class SomeImpl implements SomeInterface {
    /**
     * Выполняет действие путем вывода символа 'A' в консоль.
     */
    @Override
    public void doSomething() {
        System.out.print("A");
    }
}
