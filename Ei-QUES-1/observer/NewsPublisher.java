package observer;

import java.util.*;

public class NewsPublisher implements Subject {
    private List<Observer> readers = new ArrayList<>();

    public void addObserver(Observer o) {
        readers.add(o);
    }

    public void removeObserver(Observer o) {
        readers.remove(o);
    }

    public void notifyObservers(String message) {
        for (Observer reader : readers) {
            reader.update(message);
        }
    }
}