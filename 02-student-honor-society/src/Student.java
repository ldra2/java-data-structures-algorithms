/**
 * Author: Luis
 * Date: March 8, 2026
 * Project: Project 2 - Honor Society Eligibility
 * Description: Base class handling common student attributes and the static threshold.
 */
public class Student {
    private String name;
    private int creditHours;
    private double qualityPoints;
    private static double gpaThreshold;

    // Constructor
    public Student(String name, int creditHours, double qualityPoints) {
        this.name = name;
        this.creditHours = creditHours;
        this.qualityPoints = qualityPoints;
    }

    // GPA formula: quality points / credit hours
    public double gpa() {
        return qualityPoints / creditHours;
    }

    // Basic eligibility based on GPA threshold
    public boolean eligibleForHonorSociety() {
        return gpa() > gpaThreshold;
    }

    public static void setGpaThreshold(double threshold) {
        gpaThreshold = threshold;
    }

    @Override
    public String toString() {
        return String.format("Name: %s GPA %.2f", name, gpa());
    }
}
