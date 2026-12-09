package after;

public class Main {
    public static void main(String[] args) {
        Garage garage = new Garage();

        MotorVehicle[] motorVehicles = {
            new Car("car"),
            new Bus("bus")
        };
        System.out.println("--- Morning Check (engines) ---");
        garage.morningCheck(motorVehicles);

        Vehicle[] allVehicles = {
            new Car("car"),
            new Bus("bus"),
            new Rickshaw("rick")
        };
        System.out.println("--- Move every vehicle ---");
        garage.moveAll(allVehicles);
    }
}
