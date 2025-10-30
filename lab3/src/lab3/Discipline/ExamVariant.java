package lab3.Discipline;

import java.util.ArrayList;
import java.util.List;

public class ExamVariant {
    private final String variantName;
    private final List<String> tasks;

    public ExamVariant(String variantName) {
        this.variantName = variantName;
        this.tasks = new ArrayList<>();
    }

    public void addTask(String taskDescription) {
        this.tasks.add(taskDescription);
    }

    @Override
    public String toString() {
        // Використання Stream API для форматування списку завдань
        String tasksStr = tasks.stream()
                .map(task -> "\n    - " + task)
                .collect(java.util.stream.Collectors.joining());
        return "Варіант '" + variantName + "':" + tasksStr;
    }
}