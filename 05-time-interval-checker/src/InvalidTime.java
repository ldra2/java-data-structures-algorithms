/**
 * Author: Luis Reyes
 * Project: Programming Project 4
 * Date: April 5, 2026
 * Description: Custom exception class that handles validation errors for the Time class.
 */

public class InvalidTime extends Exception {
    // Instance variable to save the error message
    private String message;

    /**
     * Constructor that accepts the error reason as a string.
     * @param message The specific reason the time is invalid.
     */
    public InvalidTime(String message) {
        this.message = message;
    }

    /**
     * Method that returns the saved error message.
     * @return The error message string.
     */
    @Override
    public String getMessage() {
        return message;
    }
}
