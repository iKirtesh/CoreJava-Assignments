package Day_18.com.student.service;

import static Day_18.com.student.validations.StudentValidations.validateAllStudents;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import Day_18.com.student.core.Course;
import Day_18.com.student.core.Student;
import Day_18.com.student.custom_exception.StudentCustomException;

public class StudentServiceImpl implements StudentService {
    private ArrayList<Student> students = new ArrayList<>();
    
    public StudentServiceImpl() {
        // Initialize with some sample data
        students.add(new Student("Jeet", "jeet@gmail.com", 80, "MERN", "2000-10-30"));
        students.add(new Student("Meet", "meet@gmail.com", 90, "WEBJAVA", "2000-10-30"));
        students.add(new Student("Geet", "geet@gmail.com", 95, "DEVOPS", "2000-10-30"));
        students.add(new Student("Preet", "preet@gmail.com", 50, "COREJAVA", "2000-10-30"));
        students.add(new Student("Reet", "reet@gmail.com", 65, "DBT", "2000-10-30"));
    }
    
    @Override
    public String registerStudent(String name, String email, int marks, String course, String dob)
            throws StudentCustomException {
        Student ref = validateAllStudents(name, email, marks, course, dob, students);
        Course c = Course.valueOf(course.toUpperCase());
        if (c.getMarks() > marks) {
            throw new StudentCustomException("Minimum " + c.getMarks() + " marks required for " + c.name());
        }
        if (c.getSeats() <= 0) {
            throw new StudentCustomException("No seats available for " + c.name() + " course");
        }
        students.add(ref);
        c.setSeats(c.getSeats() - 1);
        return "Student Registered! Remaining seats in " + c.name() + ": " + c.getSeats();
    }
    
    @Override
    public void display() {
        if (students.isEmpty()) {
            System.out.println("No students registered yet!");
            return;
        }
        System.out.println("\n--- Student List ---");
        students.forEach(System.out::println);
        System.out.println("-------------------\n");
    }
    
    @Override
    public String cancleAdmission(String email) throws StudentCustomException {
        Student s2 = new Student(email);
        int index = students.indexOf(s2);
        if (index == -1) {
            throw new StudentCustomException("Student with email " + email + " not found!");
        }
        Student s1 = students.get(index);
        Course course = s1.getCourse();
        course.setSeats(course.getSeats() + 1);
        students.remove(s2);
        return "Admission cancelled for " + email + ". Updated seats in " + course.name() + ": " + course.getSeats();
    }
    
    @Override
    public String searchStudent(String email) throws StudentCustomException {
        Student s = new Student(email);
        if (students.contains(s)) {
            return "Student found: " + students.get(students.indexOf(s));
        } else {
            throw new StudentCustomException("Student with email " + email + " not found!");
        }
    }
    
    @Override
    public String searchStudentByCourse(String courseName) throws StudentCustomException {
        try {
            Course course = Course.valueOf(courseName.toUpperCase());
            StringBuilder result = new StringBuilder("Students enrolled in " + course.name() + ":\n");
            boolean found = false;
            
            for (Student s : students) {
                if (s.getCourse() == course) {
                    result.append(s.getName()).append(" (ID: ").append(s.getId()).append(")\n");
                    found = true;
                }
            }
            
            if (!found) {
                return "No students found enrolled in " + course.name();
            }
            
            return result.toString();
            
        } catch (IllegalArgumentException e) {
            throw new StudentCustomException("Invalid course name: " + courseName);
        }
    }
    
    @Override
    public void sortByEmail() {
        Collections.sort(students);
        System.out.println("Students sorted by email:");
        display();
    }
    
    @Override
    public void sortByCourseAndDob() {
        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                int courseCompare = s1.getCourse().compareTo(s2.getCourse());
                if (courseCompare == 0) {
                    return s1.getDob().compareTo(s2.getDob());
                }
                return courseCompare;
            }
        });
        System.out.println("Students sorted by course and date of birth:");
        display();
    }
}
