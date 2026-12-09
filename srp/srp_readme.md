# S: Single Responsibility Principle (SRP)

> **A class should have only ONE reason to change.** One class, one job.

## Explanation

Every class should do one job and do it well. A good way to check: ask "who or what could force me to edit this class?" If the answer is more than one thing (the university, a designer, the IT team), the class has too many jobs.

When one class does many jobs:

- Fixing one job can accidentally break another job in the same file.
- Teammates working on different jobs edit the same file and clash.
- The class gets bigger and harder to read over time.

When each job has its own class, a change touches only one small class, and everything else stays safe.

## Real-life example

A tea stall has one guy who makes tea, takes money and orders supplies. The owner says "start accepting bKash." Now that same guy has to learn the app, and while he's busy with it, the tea suffers. One change in one job disturbs the other jobs.

The better stall has a tea maker, a cashier and a supplier. A change in payment only affects the cashier.

## Example in this demo: student result system

**Files in the demo**

- before: StudentResult, Main
- after: Student, GpaCalculator, MarksheetPrinter, StudentFileSaver, Main

**Before (breaks SRP).** One class, **StudentResult**, does three jobs:

1. Calculates the GPA from the marks (grading rules)
2. Prints the marksheet (layout)
3. Saves the result (storage)

That means it has three reasons to change:

| Who asks for a change | What changes | Part of the class you must edit |
| --- | --- | --- |
| University | New grading scale | The GPA calculation |
| Designer | New marksheet layout | The printing |
| IT team | Save to a database instead of a file | The saving |

All three edits land in the same file. While fixing the layout you could break the GPA math, and teammates editing at the same time will clash.

**After (follows SRP).** Each job gets its own class:

- **Student** only holds the data (name and marks).
- **GpaCalculator** only applies the grading rules.
- **MarksheetPrinter** only decides how the marksheet looks.
- **StudentFileSaver** only handles storage.
- **Main** connects the pieces together.

For the student Rahim with marks 70, 65 and 75, both versions give the same result: GPA 3.5, a printed marksheet and a saved record. The behavior didn't change, only the structure did.

**Same three changes, before vs after**

| Change | Before | After |
| --- | --- | --- |
| New grading scale | Open the one big class (print and save are in there too) | Edit only GpaCalculator |
| New marksheet layout | Open the one big class | Edit only MarksheetPrinter |
| Save to database | Open the one big class | Edit only StudentFileSaver |

**Adding a new job: emailing the result.** Don't add an email method to **Student**. That would give Student two reasons to change: what a student holds (like a phone number) and how emails are sent (provider, message text). Make a new class, **ResultEmailSender**, and let Main call it.

## How to spot a violation

Describe the class in one sentence. If you need the word "and", it probably has too many jobs.

- "Calculates GPA and prints marksheet and saves data" has too many jobs.
- "Calculates GPA" is good.

## Common confusion

SRP does **not** mean one method per class. A GPA calculator could have five methods (average, grade point, CGPA and so on) and still follow SRP, because they all serve one job.
