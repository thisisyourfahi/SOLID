package after;

public class SiblingDiscountFee implements FeePolicy {
    
    @Override
    public double calculate(double baseFee) {
        return baseFee * 0.8;
    }
}
