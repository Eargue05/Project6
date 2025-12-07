/*
 * Represents a Coffee beverage.
 * Coffee can have:
 *  - extra shot (adds $0.50)
 *  - extra syrup (adds $0.50)
 * Coffee price = size price + extras
 */

public class Coffee extends Beverage {

    private boolean extraShot;
    private boolean extraSyrup;

    // Constant prices for add-ons
    private final double SHOT_PRICE = 0.5;
    private final double SYRUP_PRICE = 0.5;

    /**
     * @param name - coffee name
     * @param size - beverage size
     * @param extraShot - true if adding extra espresso shot
     * @param extraSyrup - true if adding extra syrup
     */
    public Coffee(String name, Size size, boolean extraShot, boolean extraSyrup) {
        super(name, Type.COFFEE, size);  // Calls the Beverage constructor
        this.extraShot = extraShot;
        this.extraSyrup = extraSyrup;
    }

    /**
     * Calculates the price:
     * base + size cost + (optional) extra shot + (optional) syrup
     */
    @Override
    public double calcPrice() {
        double price = addSizePrice();

        if (extraShot)
            price += SHOT_PRICE;

        if (extraSyrup)
            price += SYRUP_PRICE;

        return price;
    }

    @Override
    public String toString() {
        return super.toString() +
               " Extra shot: " + extraShot +
               " Extra syrup: " + extraSyrup +
               " Price: " + calcPrice();
    }

    /**
     * Checks equality including extraShot + extraSyrup fields
     */
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Coffee other = (Coffee) obj;

        return this.extraShot == other.extraShot &&
               this.extraSyrup == other.extraSyrup;
    }
}
