package N3.models;

abstract public class BubbleTeaDecorator implements BubbleTea {
    private BubbleTea bubbleTea;

    BubbleTeaDecorator(BubbleTea bubbleTea) {
        this.bubbleTea = bubbleTea;
    }
}
