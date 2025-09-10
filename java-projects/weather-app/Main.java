import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Weather App!");
        System.out.println("This application fetches and displays weather information.");

        WeatherService weatherService = new WeatherService();
        weatherService.run();
    }
}
