package weather;

public class WeatherFacade {
    private final WeatherData weatherData;
    private final AlertService alertService;
    private final ReportGenerator reportGenerator;
    private final WeatherDatabase database;
    private final LoggerUtility logger = LoggerUtility.get();

    public WeatherFacade(WeatherData weatherData, WeatherDatabase database, AlertService alertService) {
        this.weatherData = weatherData;
        this.database = database;
        this.alertService = alertService;
        this.reportGenerator = new ReportGenerator(database);

        // Wire subject to database
        this.weatherData.setDatabase(this.database);
    }

    /* Register our default observers */
    public void registerDefaultObservers() {
        weatherData.registerObserver(new CurrConDisplayObserver1(alertService));
        weatherData.registerObserver(new StatisticsDisplayObserver2());
        weatherData.registerObserver(new ForecastDisplayObserver3(alertService));
        logger.info("Default observers registered.");
    }

    /* Update weather data */
    public void updateMeasurements(float temperature, float humidity, float pressure) {
        weatherData.setMeasurements(temperature, humidity, pressure);

        // post-update actions for observers
        for (Observer o : new Observer[] {
            new CurrConDisplayObserver1(alertService),
            new StatisticsDisplayObserver2(),
            new ForecastDisplayObserver3(alertService) }) {
            o.doActions();
        }
    }
    public void generateReport() {
        reportGenerator.generateSimpleReport();
    }
    public WeatherData getWeatherData() { return weatherData; }
}
