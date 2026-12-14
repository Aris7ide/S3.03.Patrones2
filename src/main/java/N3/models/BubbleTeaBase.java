package N3.models;

public class BubbleTeaBase implements BubbleTea {

    private final String description;
    private final double cost;

    public BubbleTeaBase(String description, double cost) {
        this.description = "Bubble Tea";
        this.cost = 3.00;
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
