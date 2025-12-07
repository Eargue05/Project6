/*
 * Interface for BevShop
 * Defines all constants and required behaviors for the beverage shop.
 */

public interface BevShopInterface {

    // -------- CONSTANTS --------
    public static final int MIN_TIME = 8;              // earliest order time
    public static final int MAX_TIME = 23;             // latest order time

    public static final int MIN_AGE_FOR_ALCOHOL = 21;  // min age for alcohol

    public static final int MAX_ORDER_FOR_ALCOHOL = 3; // alcohol limit per order

    public static final int MAX_FRUIT = 5;             // smoothie fruit limit


    // -------- VALIDATION METHODS --------

    boolean isValidTime(int time);                     // time between 8–23

    boolean isValidAge(int age);                       // age >= 21

    boolean isMaxFruit(int numOfFruits);               // > MAX_FRUIT ?

    boolean isEligibleForMore();                       // alcohol limit reached?


    // -------- ORDER CREATION --------

    void startNewOrder(int time, Day day, String customerName, int customerAge);

    
    // -------- BEVERAGE PROCESSING --------

    void processCoffeeOrder(String bevName, Size size, boolean extraShot, boolean extraSyrup);

    void processAlcoholOrder(String bevName, Size size);

    void processSmoothieOrder(String bevName, Size size, int numOfFruits, boolean addProtein);


    // -------- ORDER RETRIEVAL --------

    Order getCurrentOrder();                           // shallow copy returned

    Order getOrderAtIndex(int index);                  // shallow copy of order at index


    // -------- SALES / ORDER LOOKUP --------

    int findOrder(int orderNo);                        // returns index or -1

    double totalOrderPrice(int orderNo);               // total for a specific order

    double totalMonthlySale();                         // sum of all orders

    int totalNumOfMonthlyOrders();                     // count orders this month


    // -------- SORTING --------

    void sortOrders();                                 // selection sort
}
