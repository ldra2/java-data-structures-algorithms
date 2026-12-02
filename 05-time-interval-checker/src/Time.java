/**
 * Author: Luis Reyes
 * Project: Programming Project 4
 * Date: April 5, 2026
 * Description: Immutable class representing time in HH:MM AM/PM format.
 */

public class Time implements Comparable<Time> {
    private final int hours;
    private final int minutes;
    private final String meridian;

    // Constructor for integers and meridian string
    public Time(int hours, int minutes, String meridian) throws InvalidTime {
        validate(hours, minutes, meridian);
        this.hours = hours;
        this.minutes = minutes;
        this.meridian = meridian.toUpperCase();
    }

    // Constructor for String representation "HH:MM AM"
    public Time(String timeStr) throws InvalidTime {
        try {
            String[] parts = timeStr.trim().split("\\s+");
            if (parts.length != 2) throw new Exception();
            
            String[] hMin = parts[0].split(":");
            if (hMin.length != 2) throw new Exception();

            // This ensures letters cause a NumberFormatException
            int h = Integer.parseInt(hMin[0]);
            int m = Integer.parseInt(hMin[1]);
            String mer = parts[1];

            validate(h, m, mer);
            this.hours = h;
            this.minutes = m;
            this.meridian = mer.toUpperCase();
        } catch (NumberFormatException e) {
            // Requirement: Check that hours and minutes are numeric values
            throw new InvalidTime("Hours and minutes must be numeric values.");
        } catch (Exception e) {
            throw new InvalidTime("Invalid time format. Use HH:MM AM/PM");
        }
    }

    // Ensures hours (1-12), minutes (0-59), and meridian are valid
    private void validate(int h, int m, String mer) throws InvalidTime {
        if (h < 1 || h > 12) throw new InvalidTime("Hours must be 1-12");
        if (m < 0 || m > 59) throw new InvalidTime("Minutes must be 0-59");
        if (!mer.equalsIgnoreCase("AM") && !mer.equalsIgnoreCase("PM")) {
            throw new InvalidTime("Meridian must be AM or PM");
        }
    }

    // Required for the Comparable interface
    @Override
    public int compareTo(Time other) {
        return this.toTotalMinutes() - other.toTotalMinutes();
    }

    private int toTotalMinutes() {
        int h = this.hours == 12 ? 0 : this.hours;
        int total = h * 60 + this.minutes;
        if (this.meridian.equals("PM")) total += 720;
        return total;
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d %s", hours, minutes, meridian);
    }
}
