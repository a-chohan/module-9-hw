public class Light extends Device {
    public Light(String name) {
        super(name);
    }

    @Override
    public void performAction() {
        System.out.println(name + " is now ON.");
    }
}
