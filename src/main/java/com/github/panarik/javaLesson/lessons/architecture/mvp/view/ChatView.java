package com.github.panarik.javaLesson.lessons.architecture.mvp.view;

import com.github.panarik.javaLesson.lessons.architecture.mvp.model.Message;

import java.util.List;

/**
 * View в MVP: пассивный интерфейс экрана.
 * View не содержит логики и ничего не знает о Model.
 * Умеет только две вещи:
 *  - показать данные, которые дал Presenter;
 *  - сообщить Presenter'у о действии пользователя.
 */
public interface ChatView {

    /**
     * Показать историю сообщений. Кого и как отрисовывать — решает реализация.
     */
    void showHistory(List<Message> history);

    /**
     * Сообщить, что пользователь нажал "отправить".
     * View не обрабатывает событие сама, а передаёт его наружу (Presenter'у).
     */
    void setSendListener(SendListener listener);

    interface SendListener {
        void onSend(String author, String text);
    }
}
