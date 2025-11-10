import java.util.ArrayList;
import java.util.List;

public class SmartHome {
    private List<Device> devices;

    public SmartHome() {
        devices = new ArrayList<>();
    }

    public void addDevice(Device device) {
        devices.add(device);
    }

    public void activateAllDevices() {
        for (Device device : devices) {
            device.performAction(); // Polymorphic call
        }
    }
}
