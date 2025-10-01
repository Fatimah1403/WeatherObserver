package weather;

public class ForecastDisplayObserver3 implements Observer {
    private Float lastPressure = null;
    private String forecast = "No data yet";

    @Override
    public void update(Subject subject) {
        if (subject instanceof WeatherData wd) {
            float p = wd.getPressure();
            if (lastPressure != null) {
                if (p > lastPressure)
                    forecast = "Improving weather on the way!";
                else if (p < lastPressure)
                    forecast = "Watch out for cooler, rainy weather";
                else
                    forecast = "More of the same";
            }
            lastPressure = p;
            System.out.println("Forecast: " + forecast);
        }
    }

    @Override
    public void doActions() {
        System.out.println("ForecastDisplay: notifying UI layer with forecast string...");
    }
}
