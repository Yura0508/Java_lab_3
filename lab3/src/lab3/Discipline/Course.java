package lab3.Discipline;

import lab3.*;
import lab3.Exceptions.FormulaViolationException;
import lab3.Exceptions.NotFoundException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class Course {
    private final String courseName;
    private GradingFormula formula;
    private final List<Student> students;
    private final List<Assignment> assignments;
    private final List<Grade> grades;

    public Course(String courseName) {
        this.courseName = courseName;
        this.students = new ArrayList<>();
        this.assignments = new ArrayList<>();
        this.grades = new ArrayList<>();
    }

    public String getCourseName() {
        return courseName;
    }

    public void setGradingFormula(GradingFormula formula) {
        this.formula = formula;
        System.out.println("Для курсу '" + courseName + "' встановлено формулу: " + formula);
    }

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Студента " + student.getName() + " додано до курсу '" + courseName + "'.");
    }

    public void addLab(Lab lab) throws FormulaViolationException {
        if (formula == null) {
            throw new FormulaViolationException("Спочатку встановіть формулу оцінювання для курсу.");
        }

        long currentLabCount = assignments.stream().filter(a -> a instanceof Lab).count();

        if (currentLabCount >= formula.getNumLabs()) {
            throw new FormulaViolationException("Помилка: Неможливо додати лабораторну. Формула дозволяє " + "лише " + formula.getNumLabs() + " лаб.");
        }

        if (lab.getMaxPoints() != formula.getPointsPerLab()) {
            throw new FormulaViolationException("Помилка: Максимальний бал за лаб. (" + lab.getMaxPoints() + ") не відповідає формулі (" + formula.getPointsPerLab() + ").");
        }

        assignments.add(lab);
        System.out.println("Додано лабораторну: '" + lab.getTitle() + "' (" + lab.getMaxPoints() + "б).");
    }

    public void addExam(Exam exam) throws FormulaViolationException {
        if (formula == null) {
            throw new FormulaViolationException("Спочатку встановіть формулу оцінювання для курсу.");
        }

        long currentExamCount = assignments.stream().filter(a -> a instanceof Exam).count();

        if (currentExamCount >= formula.getNumExams()) {
            throw new FormulaViolationException("Помилка: Неможливо додати екзамен. Формула дозволяє " + "лише " + formula.getNumExams() + " екз.");
        }

        if (exam.getMaxPoints() != formula.getPointsPerExam()) {
            throw new FormulaViolationException("Помилка: Максимальний бал за екзамен (" + exam.getMaxPoints() + ") не відповідає формулі (" + formula.getPointsPerExam() + ").");
        }

        assignments.add(exam);
        System.out.println("Додано екзамен: '" + exam.getTitle() + "' (" + exam.getMaxPoints() + "б).");
    }

    private Assignment findAssignment(String assignmentId) {
        return assignments.stream().filter(a -> a.getAssignmentId().
                equals(assignmentId)).findFirst().orElseThrow(() -> new NotFoundException("Завдання з ID " + assignmentId + " не знайдено."));
    }

    public void setLabDeadline(String labId, LocalDate deadline, int penaltyPerDay) {
        Assignment assignment = findAssignment(labId);
        if (assignment instanceof Lab) {
            ((Lab) assignment).setDeadline(deadline); // приведення типу, тимчасовий доступ до об’єкта як до типу Lab
            ((Lab) assignment).setPenaltyPerDay(penaltyPerDay);
            System.out.println("Для лаб. '" + assignment.getTitle() + "' встановлено дедлайн: " + deadline + ", штраф: " + penaltyPerDay + "б/день.");
        } else {
            System.out.println("Помилка: Завдання не є лабораторною.");
        }
    }

    public void addExamVariant(String examId, ExamVariant variant) {
        Assignment assignment = findAssignment(examId);
        if (assignment instanceof Exam) {
            ((Exam) assignment).addVariant(variant);
            System.out.println("До екзамену '" + assignment.getTitle() + "' додано " + variant);
        } else {
            System.out.println("Помилка: Завдання не є екзаменом.");
        }
    }

    public void gradeStudent(String studentId, String assignmentId, double score) {
        gradeStudent(studentId, assignmentId, score, LocalDate.now());
    }

    public void gradeStudent(String studentId, String assignmentId, double score, LocalDate submissionDate) {
        Student student = students.stream().filter(s -> s.getStudentId().equals(studentId)).
                findFirst().orElseThrow(() -> new NotFoundException("Студент з ID " + studentId + " не знайдений."));

        Assignment assignment = findAssignment(assignmentId);

        double originalScore = score;
        double finalScore = score;
        String penaltyMessage = "";

        if (assignment instanceof Lab) {
            Lab lab = (Lab) assignment;
            LocalDate deadline = lab.getDeadline();
            if (deadline != null && submissionDate.isAfter(deadline)) {
                long daysLate = ChronoUnit.DAYS.between(deadline, submissionDate);
                if (daysLate > 0) {
                    int penaltyPerDay = lab.getPenaltyPerDay();
                    double penaltyAmount = daysLate * penaltyPerDay;
                    finalScore = originalScore - penaltyAmount;

                    if (finalScore < 0) {
                        finalScore = 0;
                    }
                    penaltyMessage = String.format(" (Штраф: -%.1fб. за %d дн. протермінування. Оцінка знижена з %.1f до %.1f)",
                            penaltyAmount, daysLate, originalScore, finalScore);
                }
            }
        }
        grades.add(new Grade(student, assignment, finalScore));
        System.out.println("Студенту " + student.getName() + " виставлено " + finalScore + "б. за '" + assignment.getTitle() + "'." + penaltyMessage);
    }

    public void displayGradeBook() {
        System.out.println("\n--- ЖУРНАЛ УСПІШНОСТІ: " + courseName + " ---");
        if (formula == null) {
            System.out.println("Не встановлено формулу оцінювання.");
            return;
        }

        Map<Student, List<Grade>> gradesByStudent = grades.stream().collect(Collectors.groupingBy(Grade::getStudent));

        students.forEach(student -> {
            System.out.println("\nСтудент: " + student.getName());
            List<Grade> studentGrades = gradesByStudent.getOrDefault(student, new ArrayList<>());

            double totalScore = studentGrades.stream().mapToDouble(Grade::getScore).sum();

            if (studentGrades.isEmpty()) {
                System.out.println("  Немає оцінок.");
            } else {
                studentGrades.forEach(grade -> {
                    System.out.printf("  - %s: %.1f / %d\n", grade.getAssignment().getTitle(), grade.getScore(), grade.getAssignment().getMaxPoints());
                });
            }
            System.out.printf("  РАЗОМ: %.1f / %d\n", totalScore, formula.getTotalPoints());
        });
        System.out.println("----------------------------------------------");
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return courseName.equalsIgnoreCase(course.courseName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseName.toLowerCase());
    }
}