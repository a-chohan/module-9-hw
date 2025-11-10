import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        SmartHome home = new SmartHome();

        Device livingRoomLight = new Light("Living Room Light");
        Device bedroomThermostat = new Thermostat("Bedroom Thermostat");
        Device kitchenSpeaker = new Speaker("Kitchen Speaker");

        home.addDevice(livingRoomLight);
        home.addDevice(bedroomThermostat);
        home.addDevice(kitchenSpeaker);

        System.out.println("Activating all smart devices:");
        home.activateAllDevices();
    }
}

