package after;

public class Vehicle {
    protected String name;

    public Vehicle(String name) {
        this.name = name;
    }

    public void move() {
        System.out.println(name + ": moving");
    }
}
