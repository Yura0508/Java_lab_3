package lab3.Discipline;

import java.util.UUID;

public abstract class Assignment {
    protected final String assignmentId;
    protected final String title;
    protected final int maxPoints;

    public Assignment(String title, int maxPoints) {
        this.assignmentId = UUID.randomUUID().toString();
        this.title = title;
        this.maxPoints = maxPoints;
    }

    public String getAssignmentId() {
        return assignmentId;
    }

    public String getTitle() {
        return title;
    }

    public int getMaxPoints() {
        return maxPoints;
    }

    public abstract String getType();
}