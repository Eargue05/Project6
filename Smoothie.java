/*
 * Represents a Smoothie beverage.
 * Smoothies can add:
 *  - fruit (each fruit costs $0.50)
 *  - protein powder (+$1.50)
 */

public class Smoothie extends Beverage {

    private int numFruits;
    private boolean proteinPowder;

    // Constant add-on prices
    private final double FRUIT_COST = 0.5;
    private final double PROTEIN_COST = 1.5;

    /**
     * @param name - smoothie name
     * @param size - SM/MED/LG
     * @param numFruits - number of fruits added
     * @param proteinPowder - true if protein is added
     */
    public Smoothie(String name, Size size, int numFruits, boolean proteinPowder) {
        super(name, Type.SMOOTHIE, size);
        this.numFruits = numFruits;
        this.proteinPowder = proteinPowder;
    }

    /**
     * Smoothie price = size price + fruit cost + protein cost
     */
    @Override
    public double calcPrice() {
        double price = addSizePrice();

        price += numFruits * FRUIT_COST;

        if (proteinPowder)
            price += PROTEIN_COST;

        return price;
    }

    @Override
    public String toString() {
        return super.toString() +
               " Fruits: " + numFruits +
               " Protein: " + proteinPowder +
               " Price: " + calcPrice();
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Smoothie other = (Smoothie) obj;

        return this.numFruits == other.numFruits &&
               this.proteinPowder == other.proteinPowder;
    }
}
