# MVC (Model-View-Controller)

Минимальный пример MVC на JavaFX-чате. Запуск — `main` в `MvcApp.java`.

## Роли

- **View** — `src/main/resources/mvc_scene_chat.fxml`: декларативное описание экрана (меню, история чата, поле ввода, кнопка SEND). Логики во View нет.
- **Controller** — `ChatMainController.java`: обработчики действий пользователя. Знает о View и пишет в её элементы напрямую (поля `chatArea`, `inputField` связаны с FXML через `fx:id`).
- **Model** — в этом примере данные (история чата) живут прямо в `TextArea`. В большом приложении это был бы отдельный класс с данными и бизнес-логикой.

## Что показать на семинаре

1. Поток события: кнопка SEND → `onAction="#sendMessage"` в FXML → `ChatMainController.sendMessage()` → Controller сам читает `inputField` и сам пишет в `chatArea`.
2. Отличие от MVP/MVVM: здесь Controller активно управляет View, посредника нет.
3. Меню Help → About: второй экран — та же связка View (`mvc_scene_about.fxml`) + Controller (`ChatAboutController`).

Оригинал примера (до переноса в архитектурный пакет) лежит в `lessons/lang/ui/chat/javafx`.
Сравнительный пример того же чата на MVP — в соседнем пакете `architecture/mvp`.
