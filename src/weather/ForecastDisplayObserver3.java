package weather;

public class ForecastDisplayObserver3 implements Observer {
    private Float lastPressure = null;
    private String forecast = "No data yet";
    private final AlertService alertService;
    private final LoggerUtility logger = LoggerUtility.get();

    public ForecastDisplayObserver3(AlertService alertService) {
        this.alertService = alertService;
    }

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
            if ("Watch out for cooler, rainy weather".equals(forecast)) {
                alertService.sendAlert("Forecast alert: Potential rain incoming.");
            }
        }
    }

    @Override
    public void doActions() {
        logger.info("ForecastDisplay: published forecast to UI.");
    }
}
