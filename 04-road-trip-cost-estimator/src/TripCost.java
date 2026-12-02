/**
 * Author: Luis Daniel Reyes Arias
 * Date: March 21, 2026
 * Purpose: Immutable class to store trip data and calculate total cost.
 */
public class TripCost {
    private final double distance;
    private final double gasolineCost;
    private final double gasMileage;
    private final int numberOfDays;
    private final double hotelCost;
    private final double foodCost;
    private final double attractions;

    // Constructor inmutable 
    public TripCost(double distance, double gasolineCost, double gasMileage, 
                    int numberOfDays, double hotelCost, double foodCost, double attractions) {
        this.distance = distance;
        this.gasolineCost = gasolineCost;
        this.gasMileage = gasMileage;
        this.numberOfDays = numberOfDays;
        this.hotelCost = hotelCost;
        this.foodCost = foodCost;
        this.attractions = attractions;
    }

    public double calculateTotalCost() {
        // CÃ¡lculo basado en la fÃ³rmula del proyecto
        double totalGasCost = (distance / gasMileage) * gasolineCost;
        return totalGasCost + (hotelCost + foodCost) * numberOfDays + attractions;
    }
}
