package Day_17.tester;

import static Day_17.utils.StudentCollectionUtils.populateList;
import static Day_17.utils.StudentCollectionUtils.populateMap;

import java.util.Map;

import Day_17.com.app.core.Student;
import Day_17.com.app.core.Subject;

public class Tester {
    public static void main(String[] args) {
        // Get the populated map of students
        Map<String, Student> map = populateMap(populateList());
        
        // Example 1: Print all students
        System.out.println("--- All Students ---");
        map.values().forEach(System.out::println);
        
        // Example 2: Filter students by subject (JAVA)
        System.out.println("\n--- Students with JAVA subject ---");
        map.values().stream()
           .filter(s -> s.getSubject() == Subject.JAVA)
           .forEach(System.out::println);
        
        // Example 3: Sum of GPAs of students from Maharashtra (MH)
        System.out.println("\n--- Sum of GPAs of students from MH ---");
        double sumMHGPA = map.values().stream()
                          .filter(s -> s.getAddress().getState().equals("MH"))
                          .mapToDouble(Student::getGpa)
                          .sum();
        System.out.println("Sum of GPAs: " + sumMHGPA);
        
        // Example 4: Student with highest GPA in DBT
        System.out.println("\n--- Student with highest GPA in DBT ---");
        map.values().stream()
           .filter(s -> s.getSubject() == Subject.DBT)
           .max((s1, s2) -> Double.compare(s1.getGpa(), s2.getGpa()))
           .ifPresent(s -> System.out.println("Name: " + s.getName() + ", GPA: " + s.getGpa()));
        
        // Example 5: Students with GPA < 5.0
        System.out.println("\n--- Students with GPA < 5.0 ---");
        map.values().stream()
           .filter(s -> s.getGpa() < 5.0)
           .forEach(System.out::println);
        
        // Example 6: Students in a specific subject with GPA > threshold
        System.out.println("\n--- Students in DBT with GPA > 7.5 ---");
        Subject subject = Subject.DBT;
        double minGPA = 7.5;
        map.values().stream()
           .filter(s -> s.getSubject() == subject && s.getGpa() > minGPA)
           .forEach(System.out::println);
    }
}
