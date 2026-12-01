package com.github.panarik.javaLesson.lessons.architecture.mvp.presenter;

import com.github.panarik.javaLesson.lessons.architecture.mvp.model.ChatModel;
import com.github.panarik.javaLesson.lessons.architecture.mvp.model.ChatModelListener;
import com.github.panarik.javaLesson.lessons.architecture.mvp.model.Message;
import com.github.panarik.javaLesson.lessons.architecture.mvp.view.ChatView;

import java.util.List;

/**
 * Presenter в MVP: посредник между Model и View.
 *  - получает события пользователя от View;
 *  - меняет Model;
 *  - подписан на изменения Model и обновляет View новыми данными.
 * Работает с View только через интерфейс {@link ChatView},
 * поэтому консольный View можно заменить на JavaFX/Android без изменений здесь.
 */
public class ChatPresenter implements ChatModelListener {

    private final ChatModel model;
    private final ChatView view;

    public ChatPresenter(ChatModel model, ChatView view) {
        this.model = model;
        this.view = view;

        // Presenter слушает и View, и Model — вся логика сосредоточена здесь.
        this.view.setSendListener(this::onSendMessage);
        this.model.addListener(this);
    }

    /**
     * Показать экран: первичная отрисовка текущего состояния.
     */
    public void start() {
        view.showHistory(model.getHistory());
    }

    private void onSendMessage(String author, String text) {
        model.addMessage(author, text);
    }

    @Override
    public void onHistoryChanged(List<Message> history) {
        view.showHistory(history);
    }
}
