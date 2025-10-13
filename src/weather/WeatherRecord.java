package weather;

import java.time.Instant;

public class WeatherRecord {
    public final Instant timestamp;
    public final float temperature;
    public final float humidity;
    public final float pressure;

    public WeatherRecord(Instant timestamp, float temperature, float humidity, float pressure) {
        this.timestamp = timestamp;
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
    }

    public String toCsv() {
        return timestamp.toString() + "," + temperature + "," + humidity + "," + pressure;
    }

    public static WeatherRecord fromCsv(String line) {
        String[] parts = line.split(",");
        if (parts.length != 4) throw new IllegalArgumentException("Bad CSV: " + line);
        return new WeatherRecord(
                Instant.parse(parts[0]),
                Float.parseFloat(parts[1]),
                Float.parseFloat(parts[2]),
                Float.parseFloat(parts[3])
        );
    }
}
