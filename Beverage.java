/*
 * Abstract class representing a general beverage.
 * Stores shared attributes: name, type, size.
 * Defines BASE_PRICE and SIZE_PRICE used in all drinks.
 * Subclasses must implement calcPrice().
 */

public abstract class Beverage {

    // Common beverage attributes
    private String name;
    private Type type;
    private Size size;

    // Base cost every drink starts from
    public static final double BASE_PRICE = 2.0;

    // Additional charge for going up a size
    public static final double SIZE_PRICE = 0.5;

    /**
     * Constructor used by subclasses
     * @param name - beverage name
     * @param type - COFFEE, SMOOTHIE, ALCOHOL
     * @param size - SMALL, MEDIUM, LARGE
     */
    public Beverage(String name, Type type, Size size) {
        this.name = name;
        this.type = type;
        this.size = size;
    }

    /**
     * Calculates base price + added cost for size.
     * SMALL = base price
     * MEDIUM = base + 0.5
     * LARGE = base + 1.0
     */
    public double addSizePrice() {
        switch (size) {
            case MEDIUM:
                return BASE_PRICE + SIZE_PRICE;
            case LARGE:
                return BASE_PRICE + (2 * SIZE_PRICE);
            default:
                return BASE_PRICE; // Small has no additional cost
        }
    }

    /**
     * Every subclass must define how the final price is calculated.
     */
    public abstract double calcPrice();

    @Override
    public String toString() {
        return name + ", " + size;
    }

    /**
     * Checks equality of:
     * - name
     * - size
     * - type
     * Subclasses add their own comparisons.
     */
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Beverage)) return false;
        Beverage other = (Beverage) obj;

        return this.name.equals(other.name) &&
               this.type == other.type &&
               this.size == other.size;
    }

    // Getters & setters
    public String getName() { return name; }
    public Type getType() { return type; }
    public Size getSize() { return size; }

    public void setName(String name) { this.name = name; }
    public void setSize(Size size) { this.size = size; }
}
