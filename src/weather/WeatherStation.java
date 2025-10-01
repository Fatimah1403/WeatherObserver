package weather;

public class WeatherStation {
    public static void main(String[] args) {
        // (i) Register observers with subject
        WeatherData weatherData = new WeatherData();

        Observer current  = new CurrConDisplayObserver1();
        Observer stats    = new StatisticsDisplayObserver2();
        Observer forecast = new ForecastDisplayObserver3();

        weatherData.registerObserver(current);
        weatherData.registerObserver(stats);
        weatherData.registerObserver(forecast);

        // (ii) Subject's state changes (each setMeasurements triggers notify->update)
        System.out.println("=== Update #1 ===");
        weatherData.setMeasurements(80f, 65f, 30.4f);

        System.out.println("=== Update #2 ===");
        weatherData.setMeasurements(82f, 70f, 29.2f);

        System.out.println("=== Update #3 ===");
        weatherData.setMeasurements(78f, 90f, 29.2f);

        // (iii) Affect observers accordingly (post-update actions)
        current.doActions();
        stats.doActions();
        forecast.doActions();
    }
}