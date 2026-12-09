package before;

public class Rickshaw extends Vehicle {
    
    public Rickshaw(String name) {
        super(name);
    }

    @Override
    public void startEngine() {
        throw new UnsupportedOperationException(name + " has no engine!");
    }
}
