package com.example.injector;

import com.example.annotation.AutoInjectable;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Properties;

/**
 * Класс, отвечающий за внедрение зависимостей в объекты.
 *
 * <p>Injector использует Reflection API для сканирования полей объектов на наличие
 * аннотации {@link AutoInjectable} и инициализирует их экземплярами классов,
 * указанных в файле конфигурации config.properties.</p>
 *
 * <p>Конфигурация загружается из ресурсов проекта. Формат конфигурации:</p>
 * <pre>
 *     com.example.interfaces.SomeInterface=com.example.impl.SomeImpl
 * </pre>
 */
public class Injector {

    private final Properties properties;

    /**
     * Конструктор по умолчанию загружает настройки из файла config.properties.
     *
     * <p>Если файл не найден или произошла ошибка при загрузке, выводится сообщение об ошибке.</p>
     */
    public Injector() {
        properties = new Properties();
        try (InputStream input = Injector.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                System.out.println("Sorry, unable to find config.properties");
                return;
            }
            properties.load(input);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    /**
     * Метод принимает любой объект, сканирует его поля на наличие аннотации {@link AutoInjectable}
     * и инициализирует их экземплярами классов, указанных в properties.
     *
     * <p>Алгоритм работы:</p>
     * <ol>
     *     <li>Получить все поля объекта через Reflection</li>
     *     <li>Для каждого поля проверить наличие аннотации {@link AutoInjectable}</li>
     *     <li>Найти имя реализации в properties файле по типу поля</li>
     *     <li>Создать новый экземпляр реализации через конструктор без параметров</li>
     *     <li>Установить значение поля</li>
     * </ol>
     *
     * @param object Объект, в который нужно внедрить зависимости.
     * @param <T>    Тип объекта.
     * @return Тот же объект с внедренными зависимостями.
     * @throws NullPointerException если object равен null
     */
    public <T> T inject(T object) {
        if (object == null) {
            throw new NullPointerException("Object to inject cannot be null");
        }

        Class<?> clazz = object.getClass();
        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {
            // Проверяем, помечено ли поле аннотацией
            if (field.isAnnotationPresent(AutoInjectable.class)) {
                // Получаем тип поля (интерфейс)
                String interfaceName = field.getType().getName();

                // Ищем реализацию в properties файле
                String implClassName = properties.getProperty(interfaceName);

                if (implClassName != null) {
                    try {
                        // Загружаем класс реализации
                        Class<?> implClass = Class.forName(implClassName);
                        // Создаем новый экземпляр этого класса
                        Object implInstance = implClass.getDeclaredConstructor().newInstance();

                        // Разрешаем доступ к приватным полям
                        field.setAccessible(true);
                        // Устанавливаем значение поля
                        field.set(object, implInstance);
                    } catch (ClassNotFoundException e) {
                        System.err.println("Implementation class not found: " + implClassName);
                    } catch (Exception e) {
                        System.err.println("Error injecting dependency for field: " + field.getName());
                        e.printStackTrace();
                    }
                } else {
                    System.out.println("Implementation for " + interfaceName + " not found in properties.");
                }
            }
        }
        return object;
    }
}
