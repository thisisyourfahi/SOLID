package after;

public class MeritScholarshipFee implements FeePolicy {
    
    @Override
    public double calculate(double baseFee) {
        return baseFee * 0.5;
    }
}
