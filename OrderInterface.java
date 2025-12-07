/*
 * Interface for an Order
 * Defines the behaviors required for adding beverages,
 * retrieving beverages, calculating totals, and weekend checks.
 */

public interface OrderInterface {

    // ----------------------------
    // Add Beverage Methods
    // ----------------------------

    // Adds a Coffee beverage
    void addNewBeverage(String bevName, Size size, boolean extraShot, boolean extraSyrup);

    // Adds an Alcohol beverage
    void addNewBeverage(String bevName, Size size);

    // Adds a Smoothie beverage
    void addNewBeverage(String bevName, Size size, int numOfFruits, boolean addProtein);


    // ----------------------------
    // Order Calculations & Lookups
    // ----------------------------

    // Returns the total price of this order
    double calcOrderTotal();

    // Returns the number of beverages in this order of a specific type
    int findNumOfBeveType(Type type);

    // Returns a shallow copy of the beverage at index itemNo
    Beverage getBeverage(int itemNo);


    // ----------------------------
    // Weekend Check
    // ----------------------------

    // Returns true if the order day is Saturday or Sunday
    boolean isWeekend();
}
