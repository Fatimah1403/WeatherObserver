package weather;

import java.sql.SQLOutput;
import java.time.LocalDateTime;

public class LoggerUtility {
    private static final LoggerUtility INSTANCE = new LoggerUtility();
    private LoggerUtility() {}
    public static LoggerUtility get() { return INSTANCE; }

    public void info(String msg) {
        System.out.println(ts() + "[INFO] " + msg);
    }
    public void warn(String msg) {
        System.out.println(ts() + "[WARN] " + msg);
    }
    public void error(String msg, Throwable t) {
        System.out.println(ts() + "[ERROR] " + msg);
        if (t != null) t.printStackTrace(System.out);
    }

    private String ts() { return LocalDateTime.now().toString(); }
}
