package before;

public class BasicPrinter implements OfficeMachine {
    @Override
    public void print(String doc) {
        System.out.println("Basic: printing " + doc);
    }

    @Override
    public void scan(String doc) {
        throw new UnsupportedOperationException("Basic printer cannot scan!");
    }

    @Override
    public void photocopy(String doc) {
        throw new UnsupportedOperationException("Basic printer cannot photocopy!");
    }
}
