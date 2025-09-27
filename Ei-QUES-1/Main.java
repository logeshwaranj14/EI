import config.AppConfig;
import factory.*;
import strategy.*;
import observer.*;
import adapter.*;
import decorator.*;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        AppConfig config = AppConfig.getInstance();
        config.setValue("mode", "production");
        System.out.println("Mode: " + config.getValue("mode"));

        Notification email = NotificationFactory.createNotification("email");
        email.send("Hello from factory!");

        List<Integer> numbers = Arrays.asList(5, 3, 8, 1);
        SortContext context = new SortContext(new BubbleSort());
        System.out.println("Bubble sort: " + context.sortNumbers(numbers));
        context.setStrategy(new QuickSort());
        System.out.println("Quick sort: " + context.sortNumbers(numbers));

        NewsPublisher publisher = new NewsPublisher();
        publisher.addObserver(new NewsReader("Alice"));
        publisher.addObserver(new NewsReader("Bob"));
        publisher.notifyObservers("Breaking news!");

        TemperatureSensor sensor = new TemperatureAdapter(new FahrenheitSensor());
        System.out.println("Temperature in Celsius: " + sensor.getTemperatureCelsius());

        Text text = new BoldText(new ItalicText(new PlainText("Hello")));
        System.out.println(text.display());
    }
}