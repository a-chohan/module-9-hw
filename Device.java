public abstract class Device {
    protected String name;

    public Device(String name) {
        this.name = name;
    }

    public abstract void performAction();

    public String getName() {
        return name;
    }
}
