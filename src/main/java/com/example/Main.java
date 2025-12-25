package com.example;

import com.example.bean.SomeBean;
import com.example.injector.Injector;

/**
 * Главный класс приложения для демонстрации работы Dependency Injector.
 *
 * <p>Программа создает инжектор, инициализирует бин и вызывает его методы.</p>
 */
public class Main {
    /**
     * Точка входа в приложение.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        // Создаем инжектор (он загружает конфигурацию из config.properties)
        Injector injector = new Injector();

        // Создаем бин и внедряем зависимости
        SomeBean sb = injector.inject(new SomeBean());

        // Проверяем работу внедренных зависимостей
        sb.foo();
        System.out.println(); // Новая строка после вывода

        // Вывод должен быть: AC
        // (так как SomeImpl печатает A, SODoer печатает C)
    }
}
