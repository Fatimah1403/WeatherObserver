package weather;

/**
 * Minimal "JSON" handler to avoid external libraries.
 * Accepts strings like: {"temperature":80,"humidity":65,"pressure":30.4}
 */
public class WeatherAPIHandler {

    public void applyJson(String json, WeatherFacade facade) {
        float t = parseFloat(json, "temperature");
        float h = parseFloat(json, "humidity");
        float p = parseFloat(json, "pressure");
        facade.updateMeasurements(t, h, p);
    }

    private float parseFloat(String json, String key) {
        // naive parsing; assumes well-formed input
        String needle = "\"" + key + "\":";
        int i = json.indexOf(needle);
        if (i < 0) return Float.NaN;
        int start = i + needle.length();
        int end = start;
        while (end < json.length() && " 0123456789+-.eE".indexOf(json.charAt(end)) >= 0) end++;
        return Float.parseFloat(json.substring(start, end).trim());
    }
}
