package smarthome;

public class Device {

    private String deviceName;
    private String deviceType;
    private boolean status;

    public Device(String deviceName, String deviceType) {
        this.deviceName = deviceName;
        this.deviceType = deviceType;
        this.status = false;
    }

    public void turnOn() {
        status = true;
        System.out.println(deviceName + " is ON");
    }

    public void turnOff() {
        status = false;
        System.out.println(deviceName + " is OFF");
    }

    public void displayInfo() {
        System.out.println("Device Name: " + deviceName);
        System.out.println("Device Type: " + deviceType);
        System.out.println("Status: " + (status ? "ON" : "OFF"));
        System.out.println("----------------------");
    }
}