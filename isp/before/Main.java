package before;

public class Main {
    public static void main(String[] args) {
        OfficeMachine[] machines = {
            new AllInOnePrinter(),
            new BasicPrinter()
        };

        System.out.println("--- printing ---");
        for (OfficeMachine m : machines) {
            m.print("report.pdf");
        }

        System.out.println("--- scanning ---");
        for (OfficeMachine m : machines) {
            m.scan("id-card");
        }
    }
}
