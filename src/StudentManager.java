import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentManager {

    List<Student> studentList = new ArrayList<>();

    public void addStudent(String name, int id, int age, String course, int marks) {
        if(checkExistence(id)) {
            System.out.println("This id is already exists...");
            return;
        }
        Student s1 = new Student(name,id,age,course,marks);
        studentList.add(s1);

    }

    public void viewAllStudents() {
        if(studentList.isEmpty()) {
            System.out.println("No Student is added to the database");
            return;
        }
        for(Student student: studentList) {
            System.out.println(student);
        }
    }

    public void searchStudent(int id) {
        if(!checkExistence(id)) {
            System.out.println("The Student is not found with the Id: " + id);
            return;
        }
        for (Student student : studentList) {
            if(student.getStudentId() == id) {
                System.out.println(student);
            }
        }
    }

    public Student getStudent(int id) {
        if(!checkExistence(id)) {
            System.out.println("The Student is not found with the Id: " + id);
            return null;
        }
        for (Student student : studentList) {
            if(student.getStudentId() == id) {
                return student;
            }
        }
        return null;
    }

    public void updateStudent(Scanner sc) {

        System.out.println("Enter Student Id");
        int id = sc.nextInt();
        Student s1 = getStudent(id);

        if(s1 == null) {
            System.out.println("The Student is not in the database");
            return;
        }
        System.out.println(s1);

        System.out.println("""
                            1. Update Name
                            2. Update Age
                            3. Update Course
                            4. Update Marks\s""");

        int choice = sc.nextInt();
        switch(choice) {
            case 1 :
                System.out.println("Enter the Updated name");
                String name = sc.nextLine();
                s1.setStudentName(name);
                System.out.println("The name is updated..");
                break;

            case 2:
                System.out.println("Enter the Updated Age");
                int age = sc.nextInt();
                s1.setStudentAge(age);
                System.out.println("The age is updated");
                break;

            case 3:
                System.out.println("Enter the Updated Course");
                String course = sc.next();
                s1.setCourse(course);
                System.out.println("The course is updated..");
                break;

            case 4:
                System.out.println("Enter the Updated Marks");
                int marks = sc.nextInt();
                s1.setMarks(marks);
                System.out.println("The marks are updated...");
        }
    }

    public void deleteStudent(int id) {
        if(!checkExistence(id)) {
            System.out.println("The id is invalid ");
            return;
        }
        Student s = getStudent(id);
        studentList.remove(s);
    }
    public boolean checkExistence(int id) {
        for (Student student : studentList) {
            if(student.getStudentId() == id) {
                return true;
            }
        }
        return false;
    }
}
