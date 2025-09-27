package decorator;

public class BoldText extends TextDecorator {
    public BoldText(Text innerText) {
        super(innerText);
    }

    public String display() {
        return "<b>" + super.display() + "</b>";
    }
}