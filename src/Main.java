import javax.rmi.ssl.SslRMIClientSocketFactory;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean program = true;
        StudentManager student = new StudentManager();
        while(program) {
            System.out.println("""
                    ===== Student Management System =====
                    1. Add Student
                    2. View All Students
                    3. Search Student
                    4. Update Student
                    5. Delete Student
                    6. Exit
                    """);

            System.out.println("Choose you option");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("""
                        Enter Name:
                        Enter ID:
                        Enter Age:
                        Enter Course:
                        Enter Marks:
                        """);
                String name = sc.next();
                int id = sc.nextInt();
                if(student.checkExistence(id)) {
                    System.out.println("This id is already exists");
                    continue;
                }
                int age = sc.nextInt();
                String course = sc.next();
                int marks = sc.nextInt();

                student.addStudent(name, id, age, course, marks);
            }

            if (choice == 2) {
                student.viewAllStudents();
            }

            if (choice == 3) {
                System.out.println("Enter the  Id  Whom you want to Search");
                int id = sc.nextInt();
                student.searchStudent(id);
            }

            if (choice == 4) {
                student.updateStudent(sc);
            }

            if (choice == 5) {
                System.out.println("Enter the Id Whom you want to delete ");
                int id = sc.nextInt();
                student.deleteStudent(id);
            }

            if (choice == 6) {
                program = false;
            }
        }
    }
}