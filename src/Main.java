public class Main {
    public static void main(String[] args) {
        // Create student objects
        Student[] students = new Student[5];

        students[0] = new Student("Arman Aliyev", "1001", "BDA");
        students[0].updateGPA(3.8);
        students[0].addCredits(60);

        students[1] = new Student("Alina Kim", "1002", "SE");
        students[1].updateGPA(3.2);
        students[1].addCredits(45);

        students[2] = new Student("Dias Omarov", "1003", "CS");
        students[2].updateGPA(3.5);
        students[2].addCredits(70);

        students[3] = new Student("Amina Asanova", "1004", "BDA");
        students[3].updateGPA(4.0);
        students[3].addCredits(55);

        students[4] = new Student("Askar Sadykov", "1005", "IT");
        students[4].updateGPA(2.7);
        students[4].addCredits(30);

        Course course = new Course("Object-Oriented Programming", "Alex Smith", students.length);

        System.out.println(course);
        System.out.println("\nSTUDENT RECORDS");
        // Add students to the course
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
            System.out.println(students[i]);
        }
// Display course statistics
        System.out.println("\n===== COURSE RESULTS =====");
        System.out.println("Average GPA: " + course.courseAverageGPA());
        System.out.println("Total credits: " + totalCredits(students));
        System.out.println("Honors students: " + countHonors(students));

        System.out.println("\n===== BEST STUDENTS =====");
        System.out.println("Highest GPA: " + getTopStudent(students));
        System.out.println("Most credits: " + course.highestCreditStudent());
    }
    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student student : arr) {
            if (student != null) {
                if (top == null || student.getGpa() > top.getGpa()) {
                    top = student;
                }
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
                total += student.getCredits();
            }
        }
        return total;
    }
}
