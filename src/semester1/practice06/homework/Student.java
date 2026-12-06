package semester1.practice06.homework;

public class Student {
    private String name;
    private int studentId;
    private double averageGrade;

    public Student(String name, int studentId, double averageGrade) {
        this.name = name;
        this.studentId = studentId;
        this.averageGrade = averageGrade;
    }

    public void updateGrade(double newGrade) {
        this.averageGrade = newGrade;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public double getAverageGrade() { return averageGrade; }
    public void setAverageGrade(double averageGrade) { this.averageGrade = averageGrade; }

    @Override
    public String toString() {
        return "Student{name='" + name + "', studentId=" + studentId + ", averageGrade=" + averageGrade + "}";
    }
}