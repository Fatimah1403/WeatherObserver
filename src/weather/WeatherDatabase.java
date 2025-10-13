package weather;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class WeatherDatabase {
    private final Path dbFile;
    private final LoggerUtility logger = LoggerUtility.get();

    public WeatherDatabase(String filePath) {
        this.dbFile = Paths.get(filePath);
        try{
            if (Files.notExists(dbFile)) {
                Files.createDirectories(dbFile.getParent() == null ? Paths.get(".") : dbFile.getParent());
                Files.createFile(dbFile);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to init DB file: " + dbFile.toString(), e);
        }
    }
    public void save(WeatherRecord rec) {
        try {
            Files.writeString(dbFile, rec.toCsv() + System.lineSeparator(), StandardOpenOption.APPEND);

        } catch (IOException e) {
            logger.error("DB save failed", e);
        }
    }
    public List<WeatherRecord> readAll() {
        List<WeatherRecord> list = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(dbFile)) {
                if (!line.isBlank()) list.add(WeatherRecord.fromCsv(line.trim()));
            }

        } catch (IOException e) {
            logger.error("DB read failed", e);
        }
        return null;
    }
    public  Path getDbFile() { return dbFile; }
}
