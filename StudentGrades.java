import java.util.*;

public class StudentGrades {

    public static void main(String[] args) {


        HashMap<String, Double> studentGpa = new HashMap<>();

        studentGpa.put("Ali", 3.2);
        studentGpa.put("Nigar", 3.8);
        studentGpa.put("Murad", 2.9);
        studentGpa.put("Aysel", 3.8);
        studentGpa.put("Tural", 2.5);


        double maxGpa = Collections.max(studentGpa.values());

        System.out.println("Highest GPA: " + maxGpa);
        System.out.println("Student(s) with highest GPA:");

        for (String name : studentGpa.keySet()) {
            if (studentGpa.get(name) == maxGpa) {
                System.out.println(name);
            }
        }


        double sum = 0;

        for (double gpa : studentGpa.values()) {
            sum += gpa;
        }

        double average = sum / studentGpa.size();
        System.out.println("Average GPA: " + average);


        int count = 0;

        for (double gpa : studentGpa.values()) {
            if (gpa < average) {
                count++;
            }
        }

        System.out.println("Number of students below average: " + count);
    }
}