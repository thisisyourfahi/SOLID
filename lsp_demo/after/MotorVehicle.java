package after;

public class MotorVehicle extends Vehicle {
    
    public MotorVehicle(String name) {
        super(name);
    }

    public void startEngine() {
        System.out.println(name + ": engine started");
    }
}
