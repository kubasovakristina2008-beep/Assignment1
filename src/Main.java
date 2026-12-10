import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Amina Sadykova", "S001", "Computer Science"),
            new Student("Dias Karimov", "S002", "Information Systems"),
            new Student("Dana Aliyeva", "S003", "Computer Science"),
            new Student("Arman Nurlanov", "S004", "Software Engineering"),
            new Student("Aigerim Omarova", "S005", "Information Systems")
        };
        double[] gpas = {3.85, 3.25, 3.95, 3.50, 2.90};
        int[] credits = {28, 31, 27, 34, 22};

        Course course = new Course("Introduction to Java", "A. Bekova", 6);
        System.out.println("Student records");
        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
            course.addStudent(students[i], i);
            System.out.println(students[i].toString());
        }

        System.out.println();
        System.out.println("Course summary");
        System.out.println(course.toString());
        System.out.printf(Locale.US, "Average GPA: %.2f%n", course.courseAverageGPA());
        System.out.println("Highest-credit student: " + course.highestCreditStudent());

        System.out.println();
        System.out.println("Student array results");
        System.out.println("Highest-GPA student: " + getTopStudent(students));
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits earned: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student student : arr) {
            if (student != null && (top == null || student.getGpa() > top.getGpa())) {
                top = student;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student student : arr) {
            if (student != null && student.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student student : arr) {
            if (student != null) {
                total = Math.addExact(total, student.getCredits());
            }
        }
        return total;
    }
}
