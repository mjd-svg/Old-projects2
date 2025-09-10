# Weather App

A Java-based command-line application that provides weather information for various cities using mock data.

## Features

- **Get Weather by City**: Retrieve weather information for specific cities
- **View Available Cities**: Display all cities with pre-loaded weather data
- **Random Weather Generation**: Generate realistic weather data for cities not in the database
- **Weather Advice**: Get helpful tips based on current weather conditions
- **Comprehensive Weather Data**: Includes temperature, condition, humidity, and pressure

## Project Structure

```
weather-app/
├── Main.java          # Application entry point
├── WeatherService.java # Core application logic
├── WeatherData.java   # Weather data model
└── README.md          # This documentation file
```

## How to Run

1. **Compile the application**:
   ```bash
   javac *.java
   ```

2. **Run the application**:
   ```bash
   java Main
   ```

## Usage

1. **Main Menu Options**:
   - **1. Get weather by city**: Enter a city name to get weather information
   - **2. View all available cities**: Display cities with pre-loaded weather data
   - **3. Exit**: Quit the application

2. **Weather Information Format**:
   ```
   City: CityName
   Temperature: XX.X°C
   Condition: Weather Condition
   Humidity: XX%
   Pressure: XXXX hPa
   ```

## Pre-loaded Cities

The application comes with weather data for these cities:
- New York
- London
- Tokyo
- Sydney
- Paris
- Los Angeles
- Moscow
- Dubai

## Example Usage

```
=== Weather App ===

Main Menu:
1. Get weather by city
2. View all available cities
3. Exit
Choose an option: 1

=== Get Weather by City ===
Enter city name: london

=== Weather Report ===
City: London
Temperature: 15.2°C
Condition: Rainy
Humidity: 78%
Pressure: 1008 hPa

Weather Advice:
🌧️ Don't forget your umbrella!

Main Menu:
1. Get weather by city
2. View all available cities
3. Exit
Choose an option: 1

=== Get Weather by City ===
Enter city name: berlin

City not found in database. Generating random weather data...

=== Weather Report ===
City: Berlin
Temperature: 22.3°C
Condition: Cloudy
Humidity: 45%
Pressure: 1012 hPa

Weather Advice:
☁️ Good day for a walk, might rain later.
```

## Technical Details

- **Data Storage**: Uses HashMap for storing city weather data
- **Random Generation**: Generates realistic weather data for unknown cities
- **Weather Conditions**: Supports Sunny, Cloudy, Partly Cloudy, Rainy, Snow, Foggy
- **Temperature Range**: 5°C to 40°C for generated data
- **Humidity Range**: 20% to 80% for generated data
- **Pressure Range**: 1000 to 1030 hPa for generated data

## Future Enhancements

- Real API integration with weather services
- Weather forecasting functionality
- Historical weather data
- Location-based weather using GPS
- Graphical user interface (GUI)
- Weather alerts and notifications
- Multiple temperature units (Celsius/Fahrenheit)
- Weather maps integration
