package weather;

public class CurrConDisplayObserver1 implements Observer{
    private Float temperature = null;
    private Float humidity    = null;
    private final AlertService alertService;
    private final LoggerUtility logger = LoggerUtility.get();

    public CurrConDisplayObserver1(AlertService alertService) {
        this.alertService = alertService;
    }

    @Override
    public void update(Subject subject) {
        if (subject instanceof WeatherData wd) {
            this.temperature = wd.getTemperature();
            this.humidity    = wd.getHumidity();
            System.out.printf("CurrentConditions: temp=%.1f°F, humidity=%.1f%%%n",
                    temperature, humidity);

            // simple alert example
            if (humidity != null && humidity > 85f) {
                alertService.sendAlert("High humidity alert: " + humidity + "%");
            }
        }
    }

    @Override
    public void doActions() {
        logger.info("CurrentConditionsDisplay: post-update UI render.");
    }
}
