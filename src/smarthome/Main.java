package smarthome;

public class Main {

    public static void main(String[] args) {

        Device light = new Device("Living Room Light", "Light");
        Device airCondition = new Device("Bedroom AC", "Air Conditioner");

        light.displayInfo();
        light.turnOn();
        light.displayInfo();

        airCondition.turnOn();
        airCondition.displayInfo();
    }
}