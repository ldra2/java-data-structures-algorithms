/**
 * Author: Luis
 * Date: March 8, 2026
 * Description: Subclass for graduate students requiring a Masters degree objective.
 */
public class Graduate extends Student {
    private String degreeSought;

    public Graduate(String name, int creditHours, double qualityPoints, String degreeSought) {
        super(name, creditHours, qualityPoints);
        this.degreeSought = degreeSought;
    }

    @Override
    public boolean eligibleForHonorSociety() {
        // Must meet base GPA AND seek a Masters degree
        return super.eligibleForHonorSociety() && degreeSought.equalsIgnoreCase("Masters");
    }

    @Override
    public String toString() {
        return super.toString() + " " + degreeSought.toUpperCase();
    }
}
