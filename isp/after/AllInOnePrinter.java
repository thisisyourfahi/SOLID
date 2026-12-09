package after;

public class AllInOnePrinter implements DocumentPrinter, DocumentScanner, DocumentCopier {
    
    @Override
    public void print(String doc) {
        System.out.println("AllInOne: printing " + doc);
    }

    @Override
    public void scan(String doc) {
        System.out.println("AllInOne: scanning " + doc);
    }

    @Override
    public void photocopy(String doc) {
        System.out.println("AllInOne: photocopying " + doc);
    }
}
