import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

public class WeatherService {
    private Scanner scanner;
    private Map<String, WeatherData> weatherDatabase;
    private Random random;

    public WeatherService() {
        scanner = new Scanner(System.in);
        weatherDatabase = new HashMap<>();
        random = new Random();
        
        // Initialize with some sample cities
        initializeSampleData();
    }

    private void initializeSampleData() {
        weatherDatabase.put("new york", new WeatherData("New York", 22.5, "Partly Cloudy", 65, 1013));
        weatherDatabase.put("london", new WeatherData("London", 15.2, "Rainy", 78, 1008));
        weatherDatabase.put("tokyo", new WeatherData("Tokyo", 28.7, "Sunny", 45, 1015));
        weatherDatabase.put("sydney", new WeatherData("Sydney", 19.8, "Cloudy", 60, 1012));
        weatherDatabase.put("paris", new WeatherData("Paris", 18.3, "Light Rain", 70, 1009));
        weatherDatabase.put("los angeles", new WeatherData("Los Angeles", 26.4, "Sunny", 30, 1014));
        weatherDatabase.put("moscow", new WeatherData("Moscow", 12.1, "Snow", 85, 1005));
        weatherDatabase.put("dubai", new WeatherData("Dubai", 35.9, "Clear", 25, 1010));
    }

    public void getWeatherByCity() {
        System.out.println("\n=== Get Weather by City ===");
        System.out.print("Enter city name: ");
        String city = scanner.nextLine().toLowerCase();
        
        WeatherData weather = weatherDatabase.get(city);
        if (weather != null) {
            displayWeather(weather);
        } else {
            System.out.println("City not found in database. Generating random weather data...");
            generateRandomWeather(city);
        }
    }

    private void generateRandomWeather(String cityName) {
        String[] conditions = {"Sunny", "Cloudy", "Partly Cloudy", "Rainy", "Snow", "Foggy"};
        double temperature = 5 + random.nextDouble() * 35; // 5°C to 40°C
        int humidity = 20 + random.nextInt(60); // 20% to 80%
        int pressure = 1000 + random.nextInt(30); // 1000 to 1030 hPa
        String condition = conditions[random.nextInt(conditions.length)];
        
        WeatherData weather = new WeatherData(
            capitalize(cityName),
            Math.round(temperature * 10.0) / 10.0,
            condition,
            humidity,
            pressure
        );
        
        weatherDatabase.put(cityName.toLowerCase(), weather);
        displayWeather(weather);
    }

    private String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    public void viewAllCities() {
        System.out.println("\n=== Available Cities ===");
        if (weatherDatabase.isEmpty()) {
            System.out.println("No cities in database.");
            return;
        }
        
        int i = 1;
        for (String city : weatherDatabase.keySet()) {
            System.out.println(i++ + ". " + capitalize(city));
        }
    }

    public void displayWeather(WeatherData weather) {
        System.out.println("\n=== Weather Report ===");
        System.out.println("City: " + weather.getCity());
        System.out.println("Temperature: " + weather.getTemperature() + "°C");
        System.out.println("Condition: " + weather.getCondition());
        System.out.println("Humidity: " + weather.getHumidity() + "%");
        System.out.println("Pressure: " + weather.getPressure() + " hPa");
        
        // Add some weather advice based on conditions
        System.out.println("\nWeather Advice:");
        switch (weather.getCondition().toLowerCase()) {
            case "sunny":
                System.out.println("☀️ Perfect day for outdoor activities!");
                break;
            case "rainy":
                System.out.println("🌧️ Don't forget your umbrella!");
                break;
            case "snow":
                System.out.println("❄️ Bundle up and stay warm!");
                break;
            case "cloudy":
                System.out.println("☁️ Good day for a walk, might rain later.");
                break;
            default:
                System.out.println("Enjoy your day!");
        }
    }

    public void run() {
        System.out.println("=== Weather App ===");
        
        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Get weather by city");
            System.out.println("2. View all available cities");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            
            int choice = Integer.parseInt(scanner.nextLine());
            
            switch (choice) {
                case 1:
                    getWeatherByCity();
                    break;
                case 2:
                    viewAllCities();
                    break;
                case 3:
                    System.out.println("Thank you for using the Weather App!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
