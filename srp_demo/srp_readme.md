# S: Single Responsibility Principle (SRP)

> **A class should have only ONE reason to change.**
> One class, one job.

## Folder structure

```
solid/
└── srp_demo/
    ├── README.md
    ├── before/                  (one class doing 3 jobs, breaks SRP)
    │   ├── StudentResult.java
    │   └── Main.java
    └── after/                   (one class per job, follows SRP)
        ├── Student.java
        ├── GpaCalculator.java
        ├── MarksheetPrinter.java
        ├── StudentFileSaver.java
        └── Main.java
```

**Run either version:**

```bash
cd before        # or: cd after
javac *.java
java Main
```

## 1. Picture it first

A tea stall has one guy who makes tea, takes money and orders supplies. The owner says "start accepting bKash." Now that same guy has to learn the app, and while he's fiddling with it, the tea suffers. One change in one job disturbs the other jobs.

## 2. The bad version (`before/`)

Only classes, fields, constructors and methods are used here.

```java
// before/StudentResult.java
public class StudentResult {
    private String name;
    private int[] marks;

    public StudentResult(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    // Job 1: grading rules
    public double calculateGpa() {
        int total = 0;
        for (int m : marks) {
            total += m;
        }
        double avg = (double) total / marks.length;

        if (avg >= 80) return 4.0;
        else if (avg >= 70) return 3.5;
        else if (avg >= 60) return 3.0;
        else return 2.0;
    }

    // Job 2: how the marksheet looks
    public void printMarksheet() {
        System.out.println("===== MARKSHEET =====");
        System.out.println("Name: " + name);
        System.out.println("GPA : " + calculateGpa());
        System.out.println("=====================");
    }

    // Job 3: where the data is stored
    public void saveToFile() {
        System.out.println("Saving to file: " + name + "," + calculateGpa());
    }
}
```

```java
// before/Main.java
public class Main {
    public static void main(String[] args) {
        StudentResult result = new StudentResult("Rahim", new int[]{70, 65, 75});
        result.printMarksheet();
        result.saveToFile();
    }
}
```

Output:

```
===== MARKSHEET =====
Name: Rahim
GPA : 3.5
=====================
Saving to file: Rahim,3.5
```

It works, so what's wrong?

## 3. What's wrong with it?

This one class has 3 jobs, so it has 3 reasons to change:

| Who asks for a change | What changes | Part of the class you must edit |
| --- | --- | --- |
| University | GPA rules (new grading scale) | `calculateGpa()` |
| Designer | Marksheet layout | `printMarksheet()` |
| IT team | Save to a database, not a file | `saveToFile()` |

All three edits happen in the same file. While fixing the print layout, you might accidentally break the GPA math, and teammates editing it at the same time will clash.

## 4. The fix (`after/`)

Give each job to its own class.

```java
// after/Student.java  (only holds data)
public class Student {
    private String name;
    private int[] marks;

    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() { return name; }
    public int[] getMarks() { return marks; }
}
```

```java
// after/GpaCalculator.java  (only grading rules)
public class GpaCalculator {

    public double calculate(Student student) {
        int total = 0;
        for (int m : student.getMarks()) {
            total += m;
        }
        double avg = (double) total / student.getMarks().length;

        if (avg >= 80) return 4.0;
        else if (avg >= 70) return 3.5;
        else if (avg >= 60) return 3.0;
        else return 2.0;
    }
}
```

```java
// after/MarksheetPrinter.java  (only layout)
public class MarksheetPrinter {

    public void print(Student student, double gpa) {
        System.out.println("===== MARKSHEET =====");
        System.out.println("Name: " + student.getName());
        System.out.println("GPA : " + gpa);
        System.out.println("=====================");
    }
}
```

```java
// after/StudentFileSaver.java  (only storage)
public class StudentFileSaver {

    public void save(Student student, double gpa) {
        System.out.println("Saving to file: " + student.getName() + "," + gpa);
    }
}
```

```java
// after/Main.java  (connects the pieces)
public class Main {
    public static void main(String[] args) {
        Student student = new Student("Rahim", new int[]{70, 65, 75});

        GpaCalculator calculator = new GpaCalculator();
        MarksheetPrinter printer = new MarksheetPrinter();
        StudentFileSaver saver = new StudentFileSaver();

        double gpa = calculator.calculate(student);
        printer.print(student, gpa);
        saver.save(student, gpa);
    }
}
```

The output is identical to `before/`. Behavior didn't change, only the structure did.

## 5. Same 3 changes, before vs after

| Change | `before/` | `after/` |
| --- | --- | --- |
| New grading scale | Open `StudentResult.java` (print and save are in there too) | Edit only `GpaCalculator.java` |
| New marksheet layout | Open `StudentResult.java` | Edit only `MarksheetPrinter.java` |
| Save to database | Open `StudentResult.java` | Edit only `StudentFileSaver.java` |

## 6. Adding a new job: emailing the result

Don't add `sendEmail()` to `Student`. That would give `Student` two reasons to change:

- what a student holds (add a field like `phone`)
- how emails are sent (change provider, change message text)

Give emailing its own class instead:

```java
// after/ResultEmailSender.java  (NEW file, only emailing)
public class ResultEmailSender {

    public void send(Student student, double gpa) {
        System.out.println("Emailing " + student.getName() + ": your GPA is " + gpa);
    }
}
```

Then use it in `Main`:

```java
ResultEmailSender emailer = new ResultEmailSender();
// ...
emailer.send(student, gpa);
```

Output now ends with:

```
Emailing Rahim: your GPA is 3.5
```

## 7. Self-check trick

Describe the class in one sentence. If you need "and", it probably has too many jobs.

- `StudentResult`: "calculates GPA **and** prints marksheet **and** saves data". Too many.
- `GpaCalculator`: "calculates GPA". Good.

## 8. Common confusion

SRP does **not** mean one method per class. `GpaCalculator` could have 5 methods (average, grade point, CGPA...) and still follow SRP, because they all serve one job.

## 9. Practice

1. In `after/`, the university adds a new grade "A+ = 4.0 for 90+". Which file do you edit, and why only that one?
2. A teammate says "let's add `sendEmail()` to `Student`." Is that a good idea? Why or why not?

<details>
<summary>Answers</summary>

1. Only `GpaCalculator.java`. The A+ rule is a grading rule, and grading rules live only there. `Student`, `MarksheetPrinter` and `StudentFileSaver` have no reason to change.
2. No. `Student` would get a second reason to change (email provider/message text, not just student data). Put emailing in its own class like `ResultEmailSender`.

</details>