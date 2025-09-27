package observer;

public class NewsReader implements Observer {
    private String name;

    public NewsReader(String name) {
        this.name = name;
    }

    public void update(String message) {
        System.out.println(name + " got news: " + message);
    }
}