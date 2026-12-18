
import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    int id;
    String name;
    int presentDays;
    int absentDays;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
        this.presentDays = 0;
        this.absentDays = 0;
    }

    void display() {
        System.out.println(id + " | " + name
                + " | Present: " + presentDays
                + " | Absent: " + absentDays);
    }
}

public class EmployeeAttendanceManagementSystem {

    static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Employee e : employees) {
            if (e.id == id) {
                System.out.println("Employee ID Already Exists!");
                return;
            }
        }

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        employees.add(new Employee(id, name));
        System.out.println("Employee Added Successfully!");
    }

    static void markAttendance() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        for (Employee e : employees) {
            if (e.id == id) {
                System.out.println("1. Present");
                System.out.println("2. Absent");

                System.out.print("Enter Attendance: ");
                int choice = sc.nextInt();

                if (choice == 1) {
                    e.presentDays++;
                    System.out.println("Marked Present!");
                } else if (choice == 2) {
                    e.absentDays++;
                    System.out.println("Marked Absent!");
                } else {
                    System.out.println("Invalid Choice!");
                }
                return;
            }
        }

        System.out.println("Employee Not Found!");
    }

    static void displayAttendance() {
        if (employees.isEmpty()) {
            System.out.println("No Employee Records Found!");
            return;
        }

        System.out.println("\nEmployee Attendance Report:");

        for (Employee e : employees) {
            e.display();
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE ATTENDANCE SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Mark Attendance");
            System.out.println("3. View Attendance Report");
            System.out.println("4. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addEmployee();
                    break;

                case 2:
                    markAttendance();
                    break;

                case 3:
                    displayAttendance();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
