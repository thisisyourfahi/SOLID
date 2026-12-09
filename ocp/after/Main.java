package after;

public class Main {
    public static void main(String[] args) {
        FeeCalculator calculator = new FeeCalculator();
        double baseFee = 50000;

        System.out.println("Regular: " + calculator.calculateFee(new RegularFee(), baseFee));
        System.out.println("Merit: " + calculator.calculateFee(new MeritScholarshipFee(), baseFee));
        System.out.println("Sibling: " + calculator.calculateFee(new SiblingDiscountFee(), baseFee));
    }
}
