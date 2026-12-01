package com.github.panarik.javaLesson.lessons.architecture.mvp.model;

import java.util.List;

/**
 * Слушатель изменений модели (паттерн Observer).
 * На эти события подписывается Presenter, а не View.
 */
public interface ChatModelListener {

    /**
     * Вызывается моделью, когда история сообщений изменилась.
     */
    void onHistoryChanged(List<Message> history);
}
