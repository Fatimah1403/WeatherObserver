package weather;

import java.util.List;

public class ReportGenerator {
    private final WeatherDatabase database;
    private final LoggerUtility logger = LoggerUtility.get();

    public ReportGenerator(WeatherDatabase database) {
        this.database = database;
    }

    public void generateSimpleReport() {
        List<WeatherRecord> all = database.readAll();
        if (all.isEmpty()) {
            System.out.println("Report: No records yet.");
            return;
        }

        float minT = Float.POSITIVE_INFINITY, maxT = Float.NEGATIVE_INFINITY, sumT = 0f;
        for (WeatherRecord r : all) {
            minT = Math.min(minT, r.temperature);
            maxT = Math.max(maxT, r.temperature);
            sumT += r.temperature;
        }
        float avgT = sumT / all.size();

        String msg = String.format(
                "Report: count=%d, avgTemp=%.1f°F, minTemp=%.1f°F, maxTemp=%.1f°F, source=%s",
                all.size(), avgT, minT, maxT, database.getDbFile().toAbsolutePath()
        );
        System.out.println(msg);
        logger.info(msg);
    }
}
