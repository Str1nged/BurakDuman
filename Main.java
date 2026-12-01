public class Main {
    public static void main(String[] args) {
        Thermostat thermostat = new Thermostat(20, 22);
        System.out.println(thermostat);

        thermostat.setTargetTemperature(5);
        System.out.println(thermostat.getTargetTemperature());

        thermostat.turnOn();
        System.out.println(thermostat.toString());
    }
}