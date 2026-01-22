import java.util.Scanner;

public class StudentResultSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\nEnter student name :");
            String name = sc.next();

            System.out.println("Enter marks (0 - 100) :");
            int marks = sc.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks! Please enter between 0 and 100.");
                continue;
            }

            double percentage = marks;
            String grade = calculateGrade(marks);

            System.out.println("\n----- RESULT -----");
            System.out.println("Name : " + name);
            System.out.println("Marks : " + marks);
            System.out.println("Percentage : " + percentage + "%");
            System.out.println("Grade : " + grade);

            System.out.println("\nDo you want to enter another student? (yes/no)");
            String choice = sc.next();

            if (choice.equalsIgnoreCase("no")) {
                break;
            }
        }

        sc.close();
        System.out.println("\nProgram ended.");
    }

    static String calculateGrade(int marks) {

        if (marks >= 90)
            return "A+";
        else if (marks >= 80)
            return "A";
        else if (marks >= 70)
            return "B";
        else if (marks >= 60)
            return "C";
        else if (marks >= 50)
            return "D";
        else
            return "Fail";
    }
}
