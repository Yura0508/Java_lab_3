package lab3;

import lab3.Discipline.*;
import lab3.Exceptions.DuplicateCourseException;
import lab3.Exceptions.FormulaViolationException;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        CourseManagementSystem system = new CourseManagementSystem();

        try {
            Course javaCourse = system.createCourse("Java Pro");

            try {
                system.createCourse("Java Pro");
            } catch (DuplicateCourseException e) {
                System.err.println("Помилка оброблена: " + e.getMessage());
            }

            GradingFormula formula = new GradingFormula(2, 20, 1, 60);
            javaCourse.setGradingFormula(formula);

            Lab lab1 = new Lab("lab3.Discipline.Lab 1: OOP", 20);
            Lab lab2 = new Lab("lab3.Discipline.Lab 2: Collections", 20);
            Lab lab3 = new Lab("lab3.Discipline.Lab 3: Streams", 20);

            javaCourse.addLab(lab1);
            javaCourse.addLab(lab2);

            try {
                javaCourse.addLab(lab3);
            } catch (FormulaViolationException e) {
                System.err.println("Помилка оброблена: " + e.getMessage());
            }

            try {
                Lab labWrongPoints = new Lab("lab3.Discipline.Lab 4: Wrong", 25);
                javaCourse.addLab(labWrongPoints);
            } catch (FormulaViolationException e) {
                System.err.println("Помилка оброблена (очікувана): " + e.getMessage());
            }

            Exam finalExam = new Exam("Final lab3.Lab_3.Exam", 60);
            javaCourse.addExam(finalExam);

            javaCourse.setLabDeadline(lab1.getAssignmentId(), LocalDate.now().plusDays(10), 2);
            javaCourse.setLabDeadline(lab2.getAssignmentId(), LocalDate.now().plusDays(20), 1);

            ExamVariant v1 = new ExamVariant("Варіант 1");
            v1.addTask("Написати клас, що реалізує Stream API");
            v1.addTask("Описати ієрархію Exceptions");

            ExamVariant v2 = new ExamVariant("Варіант 2");
            v2.addTask("Написати клас з використанням generics");
            v2.addTask("Різниця між final, finally, finalize");

            javaCourse.addExamVariant(finalExam.getAssignmentId(), v1);
            javaCourse.addExamVariant(finalExam.getAssignmentId(), v2);

            Student studentAlice = new Student("Аліса Коваленко");
            Student studentBob = new Student("Богдан Петренко");
            javaCourse.addStudent(studentAlice);
            javaCourse.addStudent(studentBob);

            LocalDate onTimeSubmission = LocalDate.now().plusDays(9);
            LocalDate lateSubmission = LocalDate.now().plusDays(23);
            javaCourse.gradeStudent(studentAlice.getStudentId(), lab1.getAssignmentId(), 18, onTimeSubmission);
            javaCourse.gradeStudent(studentAlice.getStudentId(), lab2.getAssignmentId(), 20, lateSubmission);
            javaCourse.gradeStudent(studentAlice.getStudentId(), finalExam.getAssignmentId(), 55);

            javaCourse.gradeStudent(studentBob.getStudentId(), lab1.getAssignmentId(), 15);

            javaCourse.displayGradeBook();

        } catch (Exception e) {
            System.err.println("Виникла критична помилка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
