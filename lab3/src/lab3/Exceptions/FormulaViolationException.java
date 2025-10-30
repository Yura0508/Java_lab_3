package lab3.Exceptions;

/*
 Виняток, що виникає при спробі додати завдання (лабораторну, екзамен),
 яке порушує встановлену формулу оцінювання курсу.
 Це checked exception.
 */
public class FormulaViolationException extends Exception {
    public FormulaViolationException(String message) {
        super(message);
    }
}