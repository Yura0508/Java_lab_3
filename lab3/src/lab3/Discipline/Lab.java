package lab3.Discipline;

import java.time.LocalDate;

public class Lab extends Assignment {
    private LocalDate deadline;
    private int penaltyPerDay;

    public Lab(String title, int maxPoints) {
        super(title, maxPoints);
    }

    @Override
    public String getType() {
        return "lab3.Discipline.Lab";
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public int getPenaltyPerDay() {
        return penaltyPerDay;
    }

    public void setPenaltyPerDay(int penaltyPerDay) {
        this.penaltyPerDay = penaltyPerDay;
    }
}