package lab3.Discipline;

import java.util.ArrayList;
import java.util.List;

public class Exam extends Assignment {
    private final List<ExamVariant> variants;

    public Exam(String title, int maxPoints) {
        super(title, maxPoints);
        this.variants = new ArrayList<>();
    }

    @Override
    public String getType() {
        return "lab3.Lab_3.Exam";
    }

    public void addVariant(ExamVariant variant) {
        this.variants.add(variant);
    }

    public List<ExamVariant> getVariants() {
        return variants;
    }
}