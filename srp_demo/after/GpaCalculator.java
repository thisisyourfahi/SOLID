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
