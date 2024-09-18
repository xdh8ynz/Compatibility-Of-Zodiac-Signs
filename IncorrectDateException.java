/*
    Исключение выбрасывается в случае, если пользователь ввел
    некорректную дату рождения
    Например, отрицательный месяц или день больше 31
 */
public class IncorrectDateException extends Exception {
    public IncorrectDateException(String message) {
        super(message);
    }
}
