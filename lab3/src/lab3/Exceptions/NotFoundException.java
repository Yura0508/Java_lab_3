package lab3.Exceptions;

/*
  Виняток, що виникає при спробі знайти неіснуючу сутність (студента, курс, завдання).
  Це unchecked exception (RuntimeException), передача невірного ID.
 */
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}