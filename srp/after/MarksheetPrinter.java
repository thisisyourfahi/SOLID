public class MarksheetPrinter {
    public void print(Student student, double gpa) {
        System.out.println("===== MARKSHEET =====");
        System.out.println("Name: " + student.getName());
        System.out.println("GPA : " + gpa);
        System.out.println("=====================");
    }
}
