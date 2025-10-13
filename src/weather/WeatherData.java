package weather;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class WeatherData implements Subject{
    private final List<Observer> observers = new ArrayList<>();
    private Float temperature, humidity, pressure;

    private WeatherDatabase database;
    private LoggerUtility logger = LoggerUtility.get();

    public void setDatabase(WeatherDatabase db) { this.database = db; }


    @Override
    public void registerObserver(Observer obs) {
        if (obs != null && !observers.contains(obs))
            observers.add(obs);
    }

    @Override
    public void removeObserver(Observer obs) {
        observers.remove(obs);
    }

    @Override
    public void notifyObservers() {
        for (Observer obs : observers) {
            obs.update(this);
        }
    }

    // --- Subject state API (getters for pull model) ---
    public float getTemperature() { return temperature == null ? Float.NaN : temperature; }
    public float getHumidity()    { return humidity == null ? Float.NaN : humidity; }
    public float getPressure()    { return pressure == null ? Float.NaN : pressure; }

    // --- State change entry point
    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        logger.info(String.format("WeatherData updated: T=%.1f H=%.1f P=%.2f", temperature, humidity, pressure));

        // Persist if configured
        if (database != null) {
            database.save(new WeatherRecord(Instant.now(), temperature, humidity, pressure));
        }

        notifyObservers();


    }
}
