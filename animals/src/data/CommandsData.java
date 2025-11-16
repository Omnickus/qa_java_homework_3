package data;

public enum CommandsData {

    exit("Выйти"),
    add("Добавить животное"),
    edit("Редактировать животное"),
    list("Список животных"),
    list_cat("Список котов"),
    list_dog("Список собак"),
    list_duck("Список птиц");

    private String command = null;

    CommandsData(String command) {
        this.command = command;
    }

    public String getName() {
        return this.command;
    }

}
