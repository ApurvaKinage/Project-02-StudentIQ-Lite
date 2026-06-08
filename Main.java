import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] studentNames = new String[100];
        int[] studentMarks = new int[100];

        int studentCount = 0;
        int choice;

        do {

            System.out.println("\n===== StudentIQ =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Find Topper");
            System.out.println("4. Calculate Average Marks");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                System.out.print("Enter Student Name: ");
                String name = input.nextLine();

                System.out.print("Enter Marks: ");
                int marks = input.nextInt();
                input.nextLine();

                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid Marks!");
                    continue;
                }

                studentNames[studentCount] = name;
                studentMarks[studentCount] = marks;

                studentCount++;

                System.out.println("Student Added Successfully!");
            }

            else if (choice == 2) {

                if (studentCount == 0) {
                    System.out.println("No student records found.");
                }

                else {

                    System.out.println("\nStudents:");

                    for (int i = 0; i < studentCount; i++) {

                        System.out.println(
                                studentNames[i] +
                                " - " +
                                studentMarks[i]);
                    }
                }
            }

            else if (choice == 3) {

                if (studentCount == 0) {

                    System.out.println("No student records found.");
                }

                else {

                    int topperIndex = 0;

                    for (int i = 1; i < studentCount; i++) {

                        if (studentMarks[i] > studentMarks[topperIndex]) {

                            topperIndex = i;
                        }
                    }

                    System.out.println("\nTopper:");
                    System.out.println(
                            studentNames[topperIndex] +
                            " - " +
                            studentMarks[topperIndex]);
                }
            }

            else if (choice == 4) {

                if (studentCount == 0) {

                    System.out.println("No student records found.");
                }

                else {

                    int totalMarks = 0;

                    for (int i = 0; i < studentCount; i++) {

                        totalMarks += studentMarks[i];
                    }

                    double average =
                            (double) totalMarks / studentCount;

                    System.out.println(
                            "Average Marks = " + average);
                }
            }

            else if (choice == 5) {

                System.out.println(
                        "Thank you for using StudentIQ!");
            }

            else {

                System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        input.close();
    }
}