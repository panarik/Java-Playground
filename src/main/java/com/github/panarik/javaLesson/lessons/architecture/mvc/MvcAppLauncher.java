package com.github.panarik.javaLesson.lessons.architecture.mvc;

/**
 * Запускалка для MvcApp из IDEA.
 *
 * Зачем нужна: если main-класс наследует javafx.application.Application,
 * JVM требует JavaFX на module-path и падает с ошибкой
 * "JavaFX runtime components are missing". IDEA по умолчанию запускает
 * классы с обычным classpath, поэтому запуск MvcApp.main напрямую падает.
 *
 * Обход: main в классе, который НЕ наследует Application, — тогда JavaFX
 * спокойно грузится с classpath. Запускай из IDEA этот класс (зелёная стрелка).
 */
public class MvcAppLauncher {

    public static void main(String[] args) {
        MvcApp.main(args);
    }
}
