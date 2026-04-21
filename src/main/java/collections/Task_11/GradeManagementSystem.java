package collections.Task_11;

import java.util.ArrayList;
import java.util.TreeMap;

public class GradeManagementSystem {

    private TreeMap<Integer, Student> studentMap = new TreeMap<>();

    // 1. Add Student
    public void addStudent(int id, String name, ArrayList<Double> grades) {
        studentMap.put(id, new Student(name, grades));
    }

    // 2. Update Grades
    public void updateGrades(int id, ArrayList<Double> newGrades) {
        Student student = studentMap.get(id);
        if (student != null) {
            student.setGrades(newGrades);
        }
    }

    // 3. Retrieve Average Grade
    public double getAverageGrade(int id) {
        Student student = studentMap.get(id);
        if (student != null) {
            return student.calculateAverage();
        }
        return 0.0;
    }

    // Utility method for demo
    public void printStudentAverage(int id) {
        Student student = studentMap.get(id);
        if (student != null) {
            System.out.println("Average grade for " + student.getName() +
                    ": " + getAverageGrade(id));
        }
    }

    // Main method for execution
    public static void main(String[] args) {

        GradeManagementSystem system = new GradeManagementSystem();

        // Sample Data
        ArrayList<Double> aliceGrades = new ArrayList<>();
        aliceGrades.add(85.0);
        aliceGrades.add(90.0);
        aliceGrades.add(78.0);

        ArrayList<Double> bobGrades = new ArrayList<>();
        bobGrades.add(88.0);
        bobGrades.add(92.0);
        bobGrades.add(80.0);

        // Add Students
        system.addStudent(1, "Alice", aliceGrades);
        system.addStudent(2, "Bob", bobGrades);

        // Update Alice's Grades
        ArrayList<Double> updatedAliceGrades = new ArrayList<>();
        updatedAliceGrades.add(87.0);
        updatedAliceGrades.add(91.0);
        updatedAliceGrades.add(82.0);

        system.updateGrades(1, updatedAliceGrades);

        // Retrieve and Print Averages
        system.printStudentAverage(1);
        system.printStudentAverage(2);
    }
}

