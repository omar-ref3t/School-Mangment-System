public class Student extends Person {

    private String studentId;
    private String major;
    private double gpa;

    public Student() {
        super(); 
    }

    public Student(String name, String address, int age, String email,
        String studentId, String major, double gpa) {
        super(name, address, age, email); 
        this.studentId = studentId;
        this.major = major;
        this.gpa = gpa;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        }
    }

    @Override
    public String toString() {
        return "Student{" +
                "Name='" + getname() + '\'' +
                ", lastName='" + getaddress() + '\'' +
                ", age=" + getage() +
                ", email='" + getemail() + '\'' +
                ", studentId='" + studentId + '\'' +
                ", major='" + major + '\'' +
                ", gpa=" + gpa +
                '}';
    }
}
