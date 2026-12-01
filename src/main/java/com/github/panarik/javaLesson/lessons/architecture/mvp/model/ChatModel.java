package com.github.panarik.javaLesson.lessons.architecture.mvp.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Model в MVP: хранит данные (историю чата) и бизнес-правила.
 * Ничего не знает ни о View, ни о Presenter.
 * Об изменениях сообщает через интерфейс {@link ChatModelListener}.
 */
public class ChatModel {

    private final List<Message> history = new ArrayList<>();
    private final List<ChatModelListener> listeners = new ArrayList<>();

    public void addListener(ChatModelListener listener) {
        listeners.add(listener);
    }

    /**
     * Бизнес-правило: пустые сообщения не сохраняем.
     */
    public void addMessage(String author, String text) {
        if (text == null || text.isBlank()) return;
        history.add(new Message(author, text));
        notifyListeners();
    }

    public List<Message> getHistory() {
        return Collections.unmodifiableList(history);
    }

    private void notifyListeners() {
        List<Message> snapshot = getHistory();
        for (ChatModelListener listener : listeners) {
            listener.onHistoryChanged(snapshot);
        }
    }
}
