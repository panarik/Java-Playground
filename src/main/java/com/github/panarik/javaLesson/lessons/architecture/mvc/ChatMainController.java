package com.github.panarik.javaLesson.lessons.architecture.mvc;


import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

/**
 * Controller в MVC.
 *
 * Что здесь важно для семинара:
 *  - Поля chatArea, inputField, btnSendMessage — это элементы View.
 *    JavaFX связывает их с FXML по fx:id. Controller держит View "за руку".
 *  - Обработчик sendMessage() сам читает поле ввода и сам пишет в chatArea —
 *    вся логика экрана и прямой доступ к элементам View в одном месте.
 *    Именно это отличает MVC от MVP, где View пассивна.
 */
public class ChatMainController {


    public TextArea chatArea;
    public ListView onLineUsers;
    public TextField inputField;
    public Button btnSendMessage;

    public void mockAction(ActionEvent actionEvent) {
    }

    public void exit(ActionEvent actionEvent) {
        Platform.exit();
    }

    public void showAbout(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/mvc_scene_about.fxml"));
            Parent root1 = fxmlLoader.load();
            Stage stage = new Stage();
            stage.setTitle("About");
            stage.setScene(new Scene(root1));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void showHelp(ActionEvent actionEvent) throws URISyntaxException, IOException {
        Desktop desktop = Desktop.getDesktop();
        desktop.browse(new URI("https://github.com/panarik/JavaLesson"));
    }

    /**
     * Действие пользователя -> Controller сам меняет View.
     * Никакого посредника (Presenter/ViewModel) здесь нет.
     */
    public void sendMessage(ActionEvent actionEvent) {
        appendTextFromTF();
    }

    private void appendTextFromTF() {
        String message = inputField.getText();
        if (message.isEmpty()) return;
        chatArea.appendText("Я: " + message + System.lineSeparator());
        inputField.clear();
    }
}
