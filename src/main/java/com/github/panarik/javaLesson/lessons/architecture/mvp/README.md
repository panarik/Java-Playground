# MVP (Model-View-Presenter)

Тот же мини-чат, что и в соседнем пакете `mvc`, но переписанный на MVP. Запуск — `main` в `MvpExample.java` (консольный пример, UI не нужен).

## Роли

- **Model** — `model/ChatModel.java`: история сообщений и бизнес-правило (пустое сообщение не сохраняется). Об изменениях сообщает через Observer (`ChatModelListener`).
- **View** — `view/ChatView.java`: пассивный интерфейс (`showHistory(...)` + `setSendListener(...)`) и его консольная реализация `ConsoleChatView.java`. Логики ноль.
- **Presenter** — `presenter/ChatPresenter.java`: вся логика экрана. Слушает и View, и Model; работает с View только через интерфейс.

## Что показать на семинаре

1. Поток события: пользователь → View → Presenter → Model → (Observer) → Presenter → View.
2. Отличие от MVC: View пассивна и ничего не знает о Model; Presenter общается с View через интерфейс, поэтому логику можно тестировать без UI.
3. Сравнить `sendMessage()` в MVC-контроллере (прямая запись в `chatArea`) с `onSendMessage()` здесь (Presenter меняет Model, View обновляется сама через подписку).
