public class WeatherData {
    private String city;
    private double temperature;
    private String condition;
    private int humidity;
    private int pressure;

    public WeatherData(String city, double temperature, String condition, int humidity, int pressure) {
        this.city = city;
        this.temperature = temperature;
        this.condition = condition;
        this.humidity = humidity;
        this.pressure = pressure;
    }

    // Getters
    public String getCity() {
        return city;
    }

    public double getTemperature() {
        return temperature;
    }

    public String getCondition() {
        return condition;
    }

    public int getHumidity() {
        return humidity;
    }

    public int getPressure() {
        return pressure;
    }

    @Override
    public String toString() {
        return String.format("%s: %.1f°C, %s, %d%% humidity, %d hPa", 
                           city, temperature, condition, humidity, pressure);
    }
}
