package Student;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Student s = new Student();

                    sc.nextLine(); // clear buffer

                    System.out.print("Enter Name: ");
                    s.setName(sc.nextLine());

                    System.out.print("Enter Age: ");
                    while (!sc.hasNextInt()) {
                        System.out.println("Enter valid age:");
                        sc.next();
                    }
                    s.setAge(sc.nextInt());

                    sc.nextLine(); // clear buffer

                    System.out.print("Enter Course: ");
                    s.setCourse(sc.nextLine());

                    System.out.print("Enter Marks: ");
                    while (!sc.hasNextDouble()) {
                        System.out.println("Enter valid marks:");
                        sc.next();
                    }
                    s.setMarks(sc.nextDouble());

                    dao.addStudent(s);
                    break;

                case 2:
                    dao.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    while (!sc.hasNextInt()) {
                        System.out.println("Enter valid ID:");
                        sc.next();
                    }
                    int id = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    while (!sc.hasNextDouble()) {
                        System.out.println("Enter valid marks:");
                        sc.next();
                    }
                    double marks = sc.nextDouble();

                    dao.updateStudent(id, marks);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    while (!sc.hasNextInt()) {
                        System.out.println("Enter valid ID:");
                        sc.next();
                    }
                    int delId = sc.nextInt();

                    dao.deleteStudent(delId);
                    break;

                case 5:
                    sc.nextLine(); // clear buffer
                    System.out.print("Enter Name to Search: ");
                    String name = sc.nextLine();

                    dao.searchStudent(name);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}