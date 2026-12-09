package after;

public class RegularFee implements FeePolicy {

    @Override
    public double calculate(double baseFee) {
        return baseFee;
    }    
}
