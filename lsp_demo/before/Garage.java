package before;

public class Garage {
    
    public void morningCheck(Vehicle[] vehicles) {
        for (Vehicle v : vehicles) {
            v.startEngine();
            v.move();
        }
    }
}
