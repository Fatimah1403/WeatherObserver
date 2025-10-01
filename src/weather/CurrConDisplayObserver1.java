package weather;

public class CurrConDisplayObserver1 implements Observer{
    private Float temperature = null;
    private Float humidity    = null;

    @Override
    public void update(Subject subject) {
        if (subject instanceof WeatherData wd) {
            this.temperature = wd.getTemperature();
            this.humidity    = wd.getHumidity();
            System.out.printf("CurrentConditions: temp=%.1f°F, humidity=%.1f%%%n",
                    temperature, humidity);
        }
    }

    @Override
    public void doActions() {
        System.out.println("CurrentConditionsDisplay: rendering UI with latest values...");
    }
}
