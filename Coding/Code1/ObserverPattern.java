//1. Observer Pattern

//Use Case: A weather station that notifies multiple display devices (like a phone app and a web dashboard) whenever there is a change in weather data.
import java.util.ArrayList;
import java.util.List;
interface WeatherSubject {
    void registerObserver(WeatherObserver observer);
    void removeObserver(WeatherObserver observer);
    void notifyObservers();
}

interface WeatherObserver {
    void update(float temperature, float humidity);
}

class WeatherStation implements WeatherSubject {
    private List<WeatherObserver> observers;
    private float temperature;
    private float humidity;

    public WeatherStation() {
        observers = new ArrayList<>();
    }

    public void registerObserver(WeatherObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(WeatherObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (WeatherObserver observer : observers) {
            observer.update(temperature, humidity);
        }
    }

    public void setWeatherData(float temperature, float humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
        notifyObservers();
    }
}
class PhoneDisplay implements WeatherObserver {
    public void update(float temperature, float humidity) {
        System.out.println("Phone Display: Temperature: " + temperature + "°C, Humidity: " + humidity + "%");
    }
}
class WebDashboard implements WeatherObserver {
    public void update(float temperature, float humidity) {
        System.out.println("Web Dashboard: Temperature: " + temperature + "°C, Humidity: " + humidity + "%");
    }
}
public class ObserverPattern {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();
        PhoneDisplay phoneDisplay = new PhoneDisplay();
        WebDashboard webDashboard = new WebDashboard();

        weatherStation.registerObserver(phoneDisplay);
        weatherStation.registerObserver(webDashboard);

        weatherStation.setWeatherData(25.0f, 60.0f);
        weatherStation.setWeatherData(30.0f, 50.0f);
    }
}