package before;

public class Main {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Car("car"),
            new Rickshaw("rickshaw")
        };

        Garage garage = new Garage();
        garage.morningCheck(vehicles);
    }
}
