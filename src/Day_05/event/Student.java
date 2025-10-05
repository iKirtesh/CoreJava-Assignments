package Day_05.event;

public class Student extends Participant {
    private String course;
    private String grade;

    public Student(String name, String email, String phone, String course) {
        super(name, email, phone);
        this.course = course;
    }

    public String getCourse() {
        return course;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return String.format("Student[%s, Course: %s, Grade: %s]", 
                           super.toString(), course, grade != null ? grade : "Not Graded");
    }
}
