package before;
public class FeeCalculator {
    public  double calculateFee(String type, double baseFee) {
        if (type.equals("regular")) {
            return baseFee;
        } else if (type.equals("merit")) {
            return baseFee * 0.5;      // 50% off
        } else if (type.equals("sibling")) {
            return baseFee * 0.8;      // 20% off
        } else {
            return baseFee;
        }
    }
}
