import java.util.ArrayList;
import java.util.Random;

/*
 * Class: CMSC203
 * Represents a single customer order. Stores beverages, customer,
 * order number, day, and provides methods to calculate totals.
 */

public class Order implements OrderInterface, Comparable<Order> {

    private int orderNumber;
    private int orderTime;
    private Day orderDay;
    private Customer customer;
    private ArrayList<Beverage> beverages = new ArrayList<>();

    public Order(int orderTime, Day orderDay, Customer customer) {
        this.orderNumber = generateOrderNumber();
        this.orderTime = orderTime;
        this.orderDay = orderDay;
        this.customer = new Customer(customer); 
    }

    private int generateOrderNumber() {
        return new Random().nextInt(80001) + 10000;
    }

    // ----------------------------
    // Implement Add Beverage Methods
    // ----------------------------

    @Override
    public void addNewBeverage(String bevName, Size size, boolean extraShot, boolean extraSyrup) {
        beverages.add(new Coffee(bevName, size, extraShot, extraSyrup));
    }

    @Override
    public void addNewBeverage(String bevName, Size size) {
        boolean weekend = isWeekend();
        beverages.add(new Alcohol(bevName, size, weekend));
    }

    @Override
    public void addNewBeverage(String bevName, Size size, int numOfFruits, boolean addProtein) {
        beverages.add(new Smoothie(bevName, size, numOfFruits, addProtein));
    }

    // ----------------------------
    // Implement Required Methods
    // ----------------------------

    @Override
    public double calcOrderTotal() {
        double total = 0;
        for (Beverage b : beverages) {
            total += b.calcPrice();
        }
        return total;
    }

    @Override
    public int findNumOfBeveType(Type type) {
        int count = 0;
        for (Beverage b : beverages) {
            if (b.getType() == type) {
                count++;
            }
        }
        return count;
    }

    @Override
    public Beverage getBeverage(int itemNo) {
        if (itemNo >= 0 && itemNo < beverages.size()) {
            return beverages.get(itemNo); 
        }
        return null;
    }

    @Override
    public boolean isWeekend() {
        return (orderDay == Day.SATURDAY || orderDay == Day.SUNDAY);
    }

    // ----------------------------
    // Helper Methods
    // ----------------------------

    public int getOrderNo() {
        return orderNumber;
    }

    @Override
    public int compareTo(Order other) {
        return Integer.compare(this.orderNumber, other.orderNumber);
    }
}
