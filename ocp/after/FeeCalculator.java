package after;

public class FeeCalculator {
    
    public double calculateFee(FeePolicy policy, double baseFee) {
        return policy.calculate(baseFee);
    }
}
