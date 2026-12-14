package N3.models;

public class LatteBase extends BubbleTeaDecorator implements BubbleTea {

    private final String description;
    private final double cost;

    public LatteBase(String description, double cost) {
        this.description = "Latte";
        this.cost = 3.50;
    }

    @Override
    public String getDescription() {
        return this.description;
    }
    @Override
    public double getCost() {
        return this.cost;
    }
}
