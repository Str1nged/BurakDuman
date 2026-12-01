public class Thermostat {
    private double currentTemperature;
    private double targetTemperature;
    private boolean on;

    public Thermostat(double currentTemperature, double targetTemperature) {
        this.currentTemperature = currentTemperature;
        this.targetTemperature = targetTemperature;
        this.on = false;
    }

    public double getCurrentTemperature() {
        return currentTemperature;
    }

    public double getTargetTemperature() {
        return targetTemperature;
    }

    public boolean isOn() {
        return on;
    }

    public void setTargetTemperature(double targetTemperature) {
        if (targetTemperature < 10) {
            this.targetTemperature = 10;
        } else if (targetTemperature > 30) {
            this.targetTemperature = 30;
        } else {
            this.targetTemperature = targetTemperature;
        }
    }

    public void turnOn() {
        on = true;
    }

    public void turnOff() {
        on = false;
    }
    public String toString() {
        if (on) {
            return "Thermostat on, current: " + currentTemperature + ", target: " + targetTemperature;
        } else {
            return "Thermostat off";
        }
    }
}


