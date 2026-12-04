import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== WELCOME TO OFFERLY =====");

        System.out.print("Enter Job ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Company Name: ");
        String companyName = sc.nextLine();

        System.out.print("Enter Job Role: ");
        String jobRole = sc.nextLine();

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        System.out.print("Enter Application Status: ");
        String status = sc.nextLine();

        JobApplication job1 = new JobApplication(
                id, companyName, jobRole, location, status);

        System.out.println("\n===== APPLICATION DETAILS =====");

        job1.display();

        // sc.close();
    }
}