public class StudentResult {
    private String name;
    private  int[] marks;

    public StudentResult(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    // job 1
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

    // job 2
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
