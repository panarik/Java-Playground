package com.github.panarik.javaLesson.lessons.architecture.mvc;


import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

/**
 * Пример паттерна MVC (Model-View-Controller) на JavaFX-чате.
 *
 * Роли в этом примере:
 *  - View: FXML-файл mvc_scene_chat.fxml — декларативное описание экрана
 *    (окно чата, поле ввода, кнопка SEND). Логики во View нет.
 *  - Controller: {@link ChatMainController} — обработчики действий пользователя.
 *    Ключевая черта MVC: Controller знает о View и пишет в её элементы напрямую
 *    (поля chatArea, inputField связываются с FXML через fx:id).
 *  - Model: в этом минимальном примере данные живут прямо в TextArea
 *    (история чата) — в большом приложении здесь был бы отдельный класс
 *    с данными и бизнес-логикой.
 *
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
        // Загружаем View из FXML. Контроллер привязан к View через fx:controller в FXML.
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("/mvc_scene_chat.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root);

        stage.setScene(scene);
        stage.setTitle("MyChat MVC");
        stage.setOnHidden(new EventHandler<WindowEvent>() {
            @Override
            public void handle(WindowEvent windowEvent) {
                System.out.println("Bye!");
            }
        });
        stage.show();
    }
}
