package before;

public class Vehicle {
    protected String name;

    public Vehicle(String name) {
        this.name = name;
    }

    public void startEngine() {
        System.out.println(name + ": engine started");
    }

    public void move() {
        System.out.println(name + ": moving");
    }
}
