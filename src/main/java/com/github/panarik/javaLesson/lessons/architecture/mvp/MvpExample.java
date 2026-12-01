package com.github.panarik.javaLesson.lessons.architecture.mvp;

import com.github.panarik.javaLesson.lessons.architecture.mvp.model.ChatModel;
import com.github.panarik.javaLesson.lessons.architecture.mvp.presenter.ChatPresenter;
import com.github.panarik.javaLesson.lessons.architecture.mvp.view.ConsoleChatView;

/**
 * Пример паттерна MVP (Model-View-Presenter) на мини-чате.
 *
 * Поток данных:
 *  пользователь → View → Presenter → Model → (Observer) → Presenter → View.
 *
 * Запуск: main этого класса. Вывод — перерисовка истории чата
 * после каждого сообщения.
 *
 * Рядом лежит пример MVC на том же чате: пакет {@code ...architecture.mvc}.
 * Сравните: в MVC контроллер сам пишет в поля View,
 * в MVP View пассивна и общается с миром только через Presenter.
 */
public class MvpExample {

    public static void main(String[] args) {

        ChatModel model = new ChatModel();

        ConsoleChatView view = new ConsoleChatView();

        ChatPresenter presenter = new ChatPresenter(model, view);

        presenter.start();

        // действия пользователя.
        view.userTypesAndSends("Я", "Привет!");
        view.userTypesAndSends("Бот", "Привет! Чем помочь?");
        view.userTypesAndSends("Я", ""); // бизнес-правило модели: пустое не отправится
        view.userTypesAndSends("Я", "Расскажи про MVP");
    }
}
