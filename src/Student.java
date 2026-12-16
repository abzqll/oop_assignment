public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        this.name = requireText(name);
        this.id = requireText(id);
        this.major = requireText(major);
        gpa = 0.0;
        credits = 0;
    }

    private static String requireText(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Student details cannot be blank.");
        }
        return text.trim();
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCredits() {
        return credits;
    }


    public void setName(String name) {
        this.name = requireText(name);
    }

    public void setId(String id) {
        this.id = requireText(id);
    }

    public void setMajor(String major) {
        this.major = requireText(major);
    }

    public void setGpa(double gpa) {
        if (!(gpa >= 0 && gpa <= 4.0)) {
            throw new IllegalArgumentException("GPA must be between 0 and 4.");
        }
        this.gpa = gpa;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative.");
        }
        this.credits = credits;
    }

    public void addCredits(int c) {
        if (c < 0) {
            throw new IllegalArgumentException("Cannot add negative credits.");
        }
        setCredits(credits + c);
    }

    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    public boolean isHonors() {
        return gpa >= 3.5;
    }

    public String toString() {
        return id + " | " + name + " | " + major
                + " | GPA: " + gpa + " | Credits: " + credits;
    }
}
