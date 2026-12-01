package com.github.panarik.javaLesson.lessons.architecture.mvc;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Пример паттерна MVC (Model-View-Controller) на JavaFX-чате.
 * <p>
 * Роли в этом примере:
 * - View: FXML-файл mvc_scene_chat.fxml — декларативное описание экрана
 * (окно чата, поле ввода, кнопка SEND). Логики во View нет.
 * - Controller: {@link ChatMainController} — обработчики действий пользователя.
 * Ключевая черта MVC: Controller знает о View и пишет в её элементы напрямую
 * (поля chatArea, inputField связываются с FXML через fx:id).
 * - Model: в этом минимальном примере данные живут прямо в TextArea
 * (история чата) — в большом приложении здесь был бы отдельный класс
 * с данными и бизнес-логикой.
 * <p>
 * Запуск: main этого класса. Откроется окно чата.
 * Сравните с соседним пакетом mvp: там View пассивна и общается
 * с миром только через Presenter.
 */
public class MvcApp extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {

        // Загружаем View из FXML.
        // Именно в вызове load() FXMLLoader читает XML и делает три вещи:
        //  1. создаёт все элементы View (TextArea, Button и т.д.);
        //  2. по строке fx:controller создаёт объект ChatMainController
        //     (Class.forName + newInstance — reflection, импорта класса нет);
        //  3. связывает их: fx:id из XML -> поля контроллера,
        //     onAction="#sendMessage" -> метод контроллера.
        FXMLLoader loader = new FXMLLoader();

        loader.setLocation(getClass().getResource("/mvc_scene_chat.fxml"));
        Parent root = loader.load(); // <- после этой строки Controller уже создан и связан с View

        Scene scene = new Scene(root);

        stage.setScene(scene);
        stage.setTitle("MyChat MVC");
        stage.setOnHidden(windowEvent -> System.out.println("Bye!"));
        stage.show();
    }
}
