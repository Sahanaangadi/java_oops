
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class StudentMarksManagement {
    public static String calculateGrade(double avg) {
        if (avg >= 90)
            return "A";
        else if (avg >= 80)
            return "B";
        else if (avg >= 70)
            return "C";
        else if (avg >= 60)
            return "D";
        else
            return "F";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Student Marks Management System");

        System.out.print("Enter number of students: ");
        int numStudents = sc.nextInt();

        System.out.print("Enter number of subjects: ");
        int numSubjects = sc.nextInt();

        String[] names = new String[numStudents];
        double[][] marks = new double[numStudents][numSubjects];
        double[] totals = new double[numStudents];
        double[] avgs = new double[numStudents];
        String[] grades = new String[numStudents];

        for (int i = 0; i < numStudents; i++) {
            sc.nextLine(); // consume newline
            System.out.print("\nEnter name of student " + (i + 1) + ": ");
            names[i] = sc.nextLine();

            double total = 0;
            for (int j = 0; j < numSubjects; j++) {
                System.out.print("Enter marks for Subject " + (j + 1) + ": ");
                marks[i][j] = sc.nextDouble();
                total += marks[i][j];
            }
            totals[i] = total;
            avgs[i] = total / numSubjects;
            grades[i] = calculateGrade(avgs[i]);
        }

        // Displaying results
        System.out.println("\n--- Student Results ---");
        for (int i = 0; i < numStudents; i++) {
            System.out.println("\nName: " + names[i]);
            System.out.print("Marks: ");
            for (int j = 0; j < numSubjects; j++) {
                System.out.print(marks[i][j] + " ");
            }
            System.out.println("\nTotal: " + totals[i]);
            System.out.printf("Average: %.2f\n", avgs[i]);
            System.out.println("Grade: " + grades[i]);
        }

        // Writing to file
        try {
            FileWriter writer = new FileWriter("student_results_java.txt");
            writer.write("--- Student Results ---\n");
            for (int i = 0; i < numStudents; i++) {
                writer.write("\nName: " + names[i] + "\n");
                writer.write("Marks: ");
                for (int j = 0; j < numSubjects; j++) {
                    writer.write(marks[i][j] + " ");
                }
                writer.write("\nTotal: " + totals[i]);
                writer.write(String.format("\nAverage: %.2f\n", avgs[i]));
                writer.write("Grade: " + grades[i] + "\n");
            }
            writer.close();
            System.out.println("\nResults saved to 'student_results_java.txt'.");
        } catch (IOException e) {
            System.out.println("An error occurred while saving the file.");
            e.printStackTrace();
        }

        sc.close();
    }
}
