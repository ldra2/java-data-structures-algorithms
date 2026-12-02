/**
 * Author: Luis
 * Date: March 8, 2026
 * Description: Subclass for undergraduate students requiring Junior or Senior status.
 */
public class Undergraduate extends Student {
    private String year;

    public Undergraduate(String name, int creditHours, double qualityPoints, String year) {
        super(name, creditHours, qualityPoints);
        this.year = year;
    }

    @Override
    public boolean eligibleForHonorSociety() {
        // Must meet base GPA AND be a Junior or Senior
        boolean rankEligible = year.equalsIgnoreCase("Junior") || year.equalsIgnoreCase("Senior");
        return super.eligibleForHonorSociety() && rankEligible;
    }

    @Override
    public String toString() {
        return super.toString() + " " + year.toUpperCase();
    }
}
