package after;

public class BasicPrinter implements DocumentPrinter {

    @Override
    public void print(String doc) {
        System.out.println("Basic: printing " + doc);
    }
    
}
