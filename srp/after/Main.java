public class Main {
    public static void main(String[] args) {
        Student student = new Student("Bohim", new int[]{10, 70, 75});

        GpaCalculator calculator = new GpaCalculator();
        MarksheetPrinter printer = new MarksheetPrinter();
        StudentFileSaver saver = new StudentFileSaver();

        double gpa = calculator.calculate(student);
        printer.print(student, gpa);
        saver.save(student, gpa);
    }
}
