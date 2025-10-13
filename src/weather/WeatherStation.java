package weather;

public class WeatherStation {
    public static void main(String[] args) {
        LoggerUtility logger = LoggerUtility.get();
        // (i) Register observers with subject
        WeatherData weatherData = new WeatherData();
        WeatherDatabase db = new WeatherDatabase("data/weather.csv");

        AlertService alerts = new AlertService();
        WeatherFacade facade = new WeatherFacade(weatherData, db, alerts);
        facade.registerDefaultObservers();

        // (ii) State changes via API handler (simulated JSON)
        WeatherAPIHandler api = new WeatherAPIHandler();

        System.out.println("=== API Update #1 ===");
        api.applyJson("{\"temperature\":80,\"humidity\":65,\"pressure\":30.4}", facade);

        System.out.println("=== API Update #2 ===");
        api.applyJson("{\"temperature\":82,\"humidity\":70,\"pressure\":29.2}", facade);

        System.out.println("=== API Update #3 ===");
        api.applyJson("{\"temperature\":78,\"humidity\":90,\"pressure\":29.2}", facade);

        // (iii) Report
        logger.info("Generating report...");
        facade.generateReport();
    }
}