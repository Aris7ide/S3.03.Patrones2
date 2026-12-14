package N3.models;

public class MatchaBase implements BubbleTea{

    private final String description;
    private final double cost;

    public MatchaBase(String description, double cost) {
        this.description = "MatchaBase";
        this.cost = 2.50;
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
