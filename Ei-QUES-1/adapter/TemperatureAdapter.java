package adapter;

public class TemperatureAdapter implements TemperatureSensor {
    private FahrenheitSensor sensor;

    public TemperatureAdapter(FahrenheitSensor sensor) {
        this.sensor = sensor;
    }

    public double getTemperatureCelsius() {
        return (sensor.readFahrenheit() - 32) * 5.0 / 9.0;
    }
}