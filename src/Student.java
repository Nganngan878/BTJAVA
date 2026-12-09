public class Student extends Person{
    private String studentID;
    public Student(String name, int age,String studentID){
        super(name,age);
        this.studentID=studentID;

    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public void study() {
        System.out.println("Student is studying...");
    }
    @Override
    public void displayInfo() {

        super.displayInfo();

        System.out.println("Student ID: " + studentID);
    }
    @Override
    public String toString() {
        return "Student[" +
                "studentID='" + studentID + '\'' +
                ']';
    }
}
