public class Speaker extends Device {
    public Speaker(String name) {
        super(name);
    }

    @Override
    public void performAction() {
        System.out.println(name + " is playing music.");
    }
}
