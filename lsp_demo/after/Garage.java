package after;

public class Garage {
    
    public void morningCheck(MotorVehicle[] vehicles) {
        for (MotorVehicle v : vehicles) {
            v.startEngine();
            v.move();
        }
    }

    public void moveAll(Vehicle[] vehicles) {
        for (Vehicle v : vehicles) {
            v.move();
        }
    }
}
