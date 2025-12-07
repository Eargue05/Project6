/*
 * Represents an Alcohol beverage.
 * Alcohol beverages cost extra +$0.60 on weekends (Sat/Sun).
 */

public class Alcohol extends Beverage {

    private boolean weekendOffer;

    // Price increase if beverage is ordered on weekend
    private final double WEEKEND_COST = 0.6;

    /**
     * @param name - alcohol name
     * @param size - SM/MED/LG
     * @param weekendOffer - true if ordered on weekend
     */
    public Alcohol(String name, Size size, boolean weekendOffer) {
        super(name, Type.ALCOHOL, size);
        this.weekendOffer = weekendOffer;
    }

    /**
     * Alcohol price = size price + weekend cost (if applicable)
     */
    @Override
    public double calcPrice() {
        double price = addSizePrice();

        if (weekendOffer)
            price += WEEKEND_COST;

        return price;
    }

    @Override
    public String toString() {
        return super.toString() +
               " Weekend: " + weekendOffer +
               " Price: " + calcPrice();
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Alcohol other = (Alcohol) obj;

        return this.weekendOffer == other.weekendOffer;
    }
}
