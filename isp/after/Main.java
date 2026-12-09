package after;

public class Main {
    public static void main(String[] args) {
        String doc = "report.pdf";

        DocumentPrinter[] printers = {
            new AllInOnePrinter(),
            new BasicPrinter()
        };
        System.out.println("--- printing ---");
        for (DocumentPrinter p : printers) {
            p.print(doc);
        }

        System.out.println("--- scanning and printing ---");
        AllInOnePrinter scanner = new AllInOnePrinter();
        scanner.scan(doc);
        scanner.photocopy(doc);

    }
}
