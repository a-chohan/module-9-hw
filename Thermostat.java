public class Thermostat extends Device {
    public Thermostat(String name) {
        super(name);
    }

    @Override
    public void performAction() {
        System.out.println(name + " is set to 72°F.");
    }
}
