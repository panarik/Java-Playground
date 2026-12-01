package com.github.panarik.javaLesson.lessons.architecture.mvp.model;

/**
 * Сообщение чата. Обычный неизменяемый объект данных.
 */
public class Message {

    private final String author;
    private final String text;

    public Message(String author, String text) {
        this.author = author;
        this.text = text;
    }

    public String getAuthor() {
        return author;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        return author + ": " + text;
    }
}
