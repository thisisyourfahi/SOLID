package before;
public class Main {
    public static void main(String[] args) {
        FeeCalculator calculator = new FeeCalculator();
        double baseFee = 50000;
        System.out.println("Regular: " + calculator.calculateFee("regular", baseFee));
        System.out.println("Merit  : " + calculator.calculateFee("merit", baseFee));
        System.out.println("Sibling: " + calculator.calculateFee("sibling", baseFee));
    }
}
