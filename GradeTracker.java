package StudentGradeTracker;

import java.util.ArrayList;
import java.util.List;

public class GradeTracker {

    private final List<Student> students = new ArrayList<>();

    public void addStudent(String name, double marks) {
        students.add(new Student(name, marks));
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n========== Student Report ==========");
        System.out.printf("%-15s %-10s%n", "Name", "Marks");
        System.out.println("------------------------------------");

        for (Student student : students) {
            System.out.printf("%-15s %-10.2f%n", student.getName(), student.getMarks());
        }

        System.out.println("------------------------------------");
        System.out.printf("Highest Marks : %.2f%n", getHighest());
        System.out.printf("Lowest Marks  : %.2f%n", getLowest());
        System.out.printf("Average Marks : %.2f%n", getAverage());
    }

    public double getAverage() {
        double sum = 0;

        for (Student student : students) {
            sum += student.getMarks();
        }

        return sum / students.size();
    }

    public double getHighest() {
        double highest = students.get(0).getMarks();

        for (Student student : students) {
            if (student.getMarks() > highest) {
                highest = student.getMarks();
            }
        }

        return highest;
    }

    public double getLowest() {
        double lowest = students.get(0).getMarks();

        for (Student student : students) {
            if (student.getMarks() < lowest) {
                lowest = student.getMarks();
            }
        }

        return lowest;
    }
}
