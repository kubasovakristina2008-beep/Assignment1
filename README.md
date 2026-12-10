# Assignment 1 — Student Management System

## A. Project overview

This Java console program stores five sample student records, enrolls the students in an introductory Java course, and reports GPA and credit statistics. It uses classes and objects to represent students and courses, and it uses arrays, loops, conditionals, and static methods to process the data.

## B. Class descriptions

| Class | Responsibility |
| --- | --- |
| `Student` | Stores the student's name, ID, major, GPA, and credits in private fields. The constructor takes the first three values and sets GPA and credits to zero. Getters read the fields and setters validate changes. `addCredits` increases credits, `updateGPA` sets the GPA, `isHonors` checks for a GPA of 3.5 or above, and `toString` formats the student record. |
| `Course` | Stores the course name, instructor, and a fixed-size roster. The constructor creates and owns the roster array, showing composition. The roster holds references to the existing `Student` objects. `addStudent` stores a student at the specified index, `courseAverageGPA` averages the occupied slots, `highestCreditStudent` finds the student with the most credits, and `toString` summarizes the course. |
| `Main` | Creates and updates five students, prints their records, and enrolls them in the course. It also demonstrates `getTopStudent`, `countHonors`, and `totalCredits` on the original student array. |

GPA uses a 0.0–4.0 scale. Blank text, invalid GPA values, negative credits, and invalid course indices are rejected. Calculations skip empty slots. An empty course gives an average of 0.0 and has no highest-credit student. If students tie for a maximum, the first matching student in array order is returned.

## C. Compile and run

Use a JDK (Java 8 or later). From the repository root, run:

```sh
cd src
javac *.java
java Main
```

All three source files need to be in the same directory.

## D. Program output

![Java console output showing five students, course statistics, and array results](docs/screenshots/program-output.png)

| Calculation | Result |
| --- | --- |
| Course average GPA | 3.49 |
| Most credits | Arman Nurlanov (34 credits) |
| Highest GPA | Dana Aliyeva (3.95) |
| Honors students | 3 |
| Total credits | 142 |

The five GPAs sum to 17.45, so the average is 17.45 ÷ 5 = 3.49. The course has six slots and five enrolled students. The empty slot is skipped, and Arman's GPA of exactly 3.50 counts toward honors.

## E. Reflection

This project helped me see how classes give each part of a program a clear responsibility. A `Student` validates its own data, while a `Course` works with the roster. Encapsulation keeps the fields private and gives the rest of the program a clear way to read or change them. For example, both `setGpa` and `updateGPA` use the same GPA validation.

The trickiest part was calculating the average with a partially filled array. I counted the occupied slots as I added up their GPAs, so the extra slot did not affect the result. Including a student with a GPA of exactly 3.50 also made it easy to see that the honors check included the boundary value.


## F. Open and run in IntelliJ IDEA

1. On the IntelliJ IDEA welcome screen, select **Get from VCS** and clone `https://github.com/kubasovakristina2008-beep/Assignment1.git`. The clone sets up `origin` automatically.
2. In **File → Project Structure**, select a JDK. If `src` is not already a source root, right-click it and choose **Mark Directory as → Sources Root**.
3. Open `src/Main.java` and click the green Run icon next to `main`. Compare the Run window output with the results in section D.

For later changes, pull `main`, create a branch, commit the changes, and use **Git → Push** to send the branch to `origin`. Open a pull request into `main` on GitHub.
