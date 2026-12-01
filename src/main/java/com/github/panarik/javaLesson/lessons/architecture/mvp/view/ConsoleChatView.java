package com.github.panarik.javaLesson.lessons.architecture.mvp.view;

import com.github.panarik.javaLesson.lessons.architecture.mvp.model.Message;

import java.util.List;

/**
 * Консольная реализация пассивного View.
 * Никакой логики: только печать того, что прислал Presenter,
 * и проброс действий пользователя в SendListener.
 */
public class ConsoleChatView implements ChatView {

    private SendListener sendListener;

    @Override
    public void showHistory(List<Message> history) {
        System.out.println("--- чат ---");
        for (Message message : history) {
            System.out.println(message);
        }
        System.out.println("-----------");
    }

    @Override
    public void setSendListener(SendListener listener) {
        this.sendListener = listener;
    }

    /**
     * Имитация действия пользователя в консольном примере.
     * В реальном UI это был бы обработчик кнопки "Отправить".
     */
    public void userTypesAndSends(String author, String text) {
        if (sendListener != null) {
            sendListener.onSend(author, text);
        }
    }
}
