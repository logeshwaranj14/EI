package decorator;

public abstract class TextDecorator implements Text {
    protected Text innerText;

    public TextDecorator(Text innerText) {
        this.innerText = innerText;
    }

    public String display() {
        return innerText.display();
    }
}