package lab3;

public class GradingFormula {
    private final int numLabs;
    private final int pointsPerLab;
    private final int numExams;
    private final int pointsPerExam;
    private final int totalPoints;

    public GradingFormula(int numLabs, int pointsPerLab, int numExams, int pointsPerExam) {
        this.numLabs = numLabs;
        this.pointsPerLab = pointsPerLab;
        this.numExams = numExams;
        this.pointsPerExam = pointsPerExam;
        this.totalPoints = (numLabs * pointsPerLab) + (numExams * pointsPerExam);
    }

    public int getNumLabs() {
        return numLabs;
    }

    public int getPointsPerLab() {
        return pointsPerLab;
    }

    public int getNumExams() {
        return numExams;
    }

    public int getPointsPerExam() {
        return pointsPerExam;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    @Override
    public String toString() {
        return String.format("Формула: %d лаб. по %dб. + %d екз. по %dб. (Всього: %d)",
                numLabs, pointsPerLab, numExams, pointsPerExam, totalPoints);
    }
}