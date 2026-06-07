

public class Student {
    private String studentName;
    private final int studentId;
    private int studentAge;
    private String course;
    private int marks;

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getStudentId() {
        return studentId;
    }


    public int getStudentAge() {
        return studentAge;
    }

    public void setStudentAge(int studentAge) {
        this.studentAge = studentAge;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public Student(String studentName, int studentId, int studentAge, String course, int marks) {
        this.studentName = studentName;
        this.studentAge = studentAge;
        this.studentId = studentId;
        this.course = course;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "course='" + course + '\'' +
                ", studentName='" + studentName + '\'' +
                ", studentId=" + studentId +
                ", studentAge=" + studentAge +
                ", marks=" + marks +
                '}';
    }
}
