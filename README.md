# 🌦️ Weather Monitoring System (Java, Observer Pattern)

## 📘 Overview

The **Weather Monitoring System** is a Java application that simulates a real-time weather data tracking environment using the **Observer Design Pattern**.  
It demonstrates how sensors and display components react dynamically to weather state changes, while data persistence, reporting, and alert mechanisms operate through modular services.

This project was developed as part of a **RUML (Rectangular UML)** research experiment, designed to explore how software structure and interactions can be visualized in spreadsheet-based UML representations.

---

## 🧩 Architecture Summary

### Core Components

| Module | Description |
|:--|:--|
| **WeatherStation (main)** | Entry point of the system. Initializes components, registers observers, and starts the simulation. |
| **WeatherData** | Acts as the *Subject*. Stores temperature, humidity, and pressure, and notifies observers when state changes occur. |
| **Observers (3)** | Implements the Observer interface:<br>• `CurrConDisplayObserver1` (current conditions)<br>• `StatisticsDisplayObserver2` (aggregated averages)<br>• `ForecastDisplayObserver3` (forecasting trend). |
| **WeatherDatabase** | Handles file persistence by saving and loading records. Includes CSV read/write capability. |
| **WeatherRecord** | Simple data object representing a single reading with temperature, humidity, pressure, and timestamp. |
| **AlertService** | Sends weather alerts when thresholds are exceeded (e.g., high humidity or falling pressure). |
| **WeatherFacade** | Simplifies interaction between WeatherData, WeatherDatabase, and other services. |
| **LoggerUtility** | Centralized logging class to trace key events and actions. |
| **WeatherAPIHandler** | Simulates JSON input from an external weather API. |
| **ReportGenerator** | Produces a summary report of recorded weather data. |

---

## 🧠 Design Pattern

The project implements the **Observer Pattern**, where:

- `WeatherData` is the **Subject**.
- `CurrConDisplayObserver1`, `StatisticsDisplayObserver2`, and `ForecastDisplayObserver3` are **Observers**.
- State changes in `WeatherData` trigger automatic updates across observers.
- The system flow is **non-recursive** — observers *pull* data but do not trigger additional updates.

---

## 📄 Use Case Summary

| Step | Description |
|:--|:--|
| **(i)** Register Components | `WeatherStation` creates all objects and registers observers with `WeatherData`. |
| **(ii)** Weather Update | `WeatherAPIHandler` feeds JSON data; `WeatherData` updates its state and saves a record to the database. |
| **(iii)** Notify Observers | `WeatherData` calls `notifyObservers()`; each observer pulls state data and performs its display or alert logic. |
| **(iv)** Generate Report | The `WeatherFacade` triggers the `ReportGenerator` to read stored CSV data and produce summaries. |

---

## 💾 Data Persistence

Weather readings are stored in a **CSV file** using the following methods:

```java
saveToCSV(WeatherRecord record);
readFromCSV();

## ⚙️ How to Run

### Requirements
- Java 21 (or compatible JDK)  
- IntelliJ IDEA or any IDE supporting Maven  
- Maven dependencies preconfigured (JUnit 5 optional for testing)

### Execution

1. **Clone the repository:**
   ```bash
   git clone https://github.com/yourusername/weather-monitoring-system.git

mvn clean compile
mvn exec:java -Dexec.mainClass="weather.WeatherStation"

View console output:
Observe real-time updates, alerts, and logs from observer classes.


---

## 🧪 Research Context

This project forms part of a larger study on **AI-assisted reverse engineering (GRUML)** — teaching AI to generate RUML diagrams directly from source code.  
The Weather Monitoring System served as the **experimental target**, extending the Observer pattern into a larger, data-driven domain.  
It demonstrates that AI can generate RUMLs that represent complex class relationships, CSV persistence, and real-time data interactions without manual diagramming.

---

## 📬 Author

**Fatimah Hassan**  
Graduate Student – M.S. Software Development, Boston University  
Research Assistant, RUML Project under Prof. Eric Braude  
📧 fkhassan@bu.edu  

---

> 🧭 *Built as part of the RUML/GRUML Research Initiative – exploring AI-assisted visualization of software architecture.*



