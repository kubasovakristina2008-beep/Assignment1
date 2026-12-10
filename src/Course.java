import java.util.Locale;

public class Course {
    private final String courseName;
    private final String instructor;
    private final Student[] students;

    public Course(String courseName, String instructor, int arraySize) {
        if (courseName == null || courseName.trim().isEmpty()
                || instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name and instructor are required.");
        }
        if (arraySize < 0) {
            throw new IllegalArgumentException("Array size cannot be negative.");
        }

        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        students = new Student[arraySize];
    }

    public void addStudent(Student s, int index) {
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Invalid course slot: " + index);
        }
        if (s == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student student : students) {
            if (student != null) {
                sum += student.getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public Student highestCreditStudent() {
        Student highest = null;
        for (Student student : students) {
            if (student != null && (highest == null
                    || student.getCredits() > highest.getCredits())) {
                highest = student;
            }
        }
        return highest;
    }

    @Override
    public String toString() {
        int count = 0;
        for (Student student : students) {
            if (student != null) {
                count++;
            }
        }
        return String.format(Locale.US, "%s | Instructor: %s | Enrolled: %d/%d",
                courseName, instructor, count, students.length);
    }
}
