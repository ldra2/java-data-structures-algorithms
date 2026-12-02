import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Author: Luis
 * Date: March 8, 2026
 * Description: Driver class to read students.txt and display eligible members.
 */
public class Project2 {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        double totalGpa = 0;
        int count = 0;

        try {
            // File must be in the project root folder
            Scanner scanner = new Scanner(new File("students.txt"));

            while (scanner.hasNextLine()) {
                String[] data = scanner.nextLine().split(" ");
                String name = data[0];
                int credits = Integer.parseInt(data[1]);
                double points = Double.parseDouble(data[2]);
                String info = data[3];

                Student s;
                if (info.equals("Masters") || info.equals("Doctorate")) {
                    s = new Graduate(name, credits, points, info);
                } else {
                    s = new Undergraduate(name, credits, points, info);
                }

                students.add(s);
                totalGpa += s.gpa();
                count++;
            }
            scanner.close();

            if (count > 0) {
                // Threshold formula: (Average + 4.0) / 2
                double threshold = ((totalGpa / count) + 4.0) / 2.0;
                Student.setGpaThreshold(threshold);

                System.out.printf("GPA threshold for membership is %.2f\n", threshold);
                for (Student s : students) {
                    if (s.eligibleForHonorSociety()) {
                        System.out.println(s.toString());
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File Not Found");
        }
    }
}
