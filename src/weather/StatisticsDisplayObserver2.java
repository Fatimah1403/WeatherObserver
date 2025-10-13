package weather;

public class StatisticsDisplayObserver2 implements Observer {
    private int count = 0;
    private float sumTemp = 0f;
    private float minTemp = Float.POSITIVE_INFINITY;
    private float maxTemp = Float.NEGATIVE_INFINITY;

    private final LoggerUtility logger = LoggerUtility.get();

    @Override
    public void update(Subject subject) {
        if (subject instanceof WeatherData wd) {
            float t = wd.getTemperature();
           if (!Float.isNaN(t)) {
               count++;
               sumTemp += t;
               minTemp = Math.min(minTemp, t);
               maxTemp = Math.max(maxTemp, t);
               System.out.printf("Statistics: avg=%.1f°F, min=%.1f°F, max=%.1f°F%n",
                       (sumTemp / count), minTemp, maxTemp);

           }
        }
    }

    @Override
    public void doActions() {
        logger.info("StatisticsDisplay: cached stats snapshot.");

    }
}
