package lab3;

import lab3.Discipline.Assignment;

public class Grade {
    private final Student student;
    private final Assignment assignment;
    private double score;

    public Grade(Student student, Assignment assignment, double score) {
        this.student = student;
        this.assignment = assignment;
        this.score = score;
    }

    public Student getStudent() {
        return student;
    }

    public Assignment getAssignment() {
        return assignment;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }
}