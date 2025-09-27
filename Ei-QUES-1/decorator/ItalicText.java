package decorator;

public class ItalicText extends TextDecorator {
    public ItalicText(Text innerText) {
        super(innerText);
    }

    public String display() {
        return "<i>" + super.display() + "</i>";
    }
}