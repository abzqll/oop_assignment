# Student Management System

This Java console application enrolls five fictional students in one course. It reports academic performance and earned credits separately. The student with the highest GPA can differ from the student with the most credits.

## Build and run

### IntelliJ IDEA

Open the project folder, select a JDK and open `src/Main.java`. Click the green arrow next to `main` and select Run.

### Terminal

With a JDK installed, run these commands from the project folder.

```sh
cd src
javac *.java
java Main
```

Start with main in Main.java. Each group of three lines creates a student, sets the GPA and adds credits. The loop then enrolls and prints each student. No input or external packages are needed.

## Classes and design

- **Student** stores private name, id, major, gpa and credits fields. The constructor accepts the first three as strings and starts GPA and credits at zero. String IDs preserve leading zeros. Getters read each field and setters validate changes. updateGPA delegates to setGpa. addCredits increases the balance. isHonors includes a GPA of exactly 3.5. toString formats one record.
- **Course** takes a course name, instructor and capacity. It creates and owns a private Student array (composition). The array holds references to existing students, so changes to a student are visible through the course. addStudent inserts or replaces a student at a zero-based index. courseAverageGPA and highestCreditStudent skip unused slots. toString summarizes the course.
- **Main** creates the objects and uses a loop to update, enroll and print each student. Three static methods scan the array. getTopStudent compares GPAs, countHonors counts qualifying records and totalCredits sums earned credits. Callers use these methods without needing to know how the loops work.

## Validation and assumptions

This example assumes a 0–4 GPA scale. Invalid grades, negative credits, blank details, nonpositive capacity and null enrollments raise IllegalArgumentException. Invalid indexes raise IndexOutOfBoundsException. For an empty course the average defaults to zero and the highest-credit student is null. Both maximum searches keep the first student in a tie.

## Output

The screenshot below captures the sample running in IntelliJ IDEA.

![Student records and results](docs/screenshots/run.jpg)

The GPA sum is 17.2, giving 17.2 / 5 = 3.44. Arman, Dias and Amina qualify for honors. Credits total 60 + 45 + 70 + 55 + 30 = 260. Dias leads with 70 credits and Amina leads with a GPA of 4.0.

## Reflection

During this assignment, I learned how to create classes, objects,
constructors and methods in Java. I also learned how to work with
arrays of objects and use getters and setters.

One of the challenges was understanding how classes interact with
each other and how to calculate the average GPA. I understood that
encapsulation helps protect data from invalid changes and makes
the code easier to understand and maintain.
