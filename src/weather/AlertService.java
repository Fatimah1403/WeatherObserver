package weather;

public class AlertService {
    private final LoggerUtility logger = LoggerUtility.get();

    public void sendAlert(String message) {
        System.out.println("[ALERT] " + message);
        logger.warn("[ALERT] " + message);
    }
}
