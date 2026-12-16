public class Course {
    private final String courseName;
    private final String instructor;
    private final Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.trim().isEmpty()
                || instructor == null || instructor.trim().isEmpty() || size <= 0) {
            throw new IllegalArgumentException("Provide course, instructor and positive capacity.");
        }
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Invalid index.");
        }

        if (s == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null && students[i].getId().equals(s.getId())) {
                throw new IllegalArgumentException("Student already exists.");
            }
        }

        students[index] = s;
    }
    
    public double courseAverageGPA() {
        double sum = 0;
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
        Student best = null;
        for (Student student : students) {
            if (student != null) {
                if (best == null || student.getCredits() > best.getCredits()) {
                    best = student;
                }
            }
        }
        return best;
    }

    public String toString() {
        return courseName + " | Instructor: " + instructor + " | Capacity: " + students.length;
    }
}
