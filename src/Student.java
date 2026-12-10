import java.util.Locale;

public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        gpa = 0.0;
        credits = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = requireText(name, "Name");
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = requireText(id, "Student ID");
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = requireText(major, "Major");
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (Double.isNaN(gpa) || gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0.");
        }
        this.gpa = gpa;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative.");
        }
        this.credits = credits;
    }

    public void addCredits(int c) {
        if (c < 0 || c > Integer.MAX_VALUE - credits) {
            throw new IllegalArgumentException("Invalid number of credits to add.");
        }
        setCredits(credits + c);
    }

    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    public boolean isHonors() {
        return gpa >= 3.5;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s (%s) | %s | GPA %.2f | %d credits",
                name, id, major, gpa, credits);
    }

    private static String requireText(String value, String label) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " cannot be blank.");
        }
        return value.trim();
    }
}
