package decorator;

public class PlainText implements Text {
    private String content;

    public PlainText(String content) {
        this.content = content;
    }

    public String display() {
        return content;
    }
}