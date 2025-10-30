package lab3.Exceptions;

/*
  Виняток, що виникає при спробі створити курс, який вже існує.
  Це checked exception, оскільки це очікувана помилка.
 */
public class DuplicateCourseException extends Exception {
    public DuplicateCourseException(String message) {
        super(message);
    }
}