import java.util.ArrayList;

/*
 * Class: CMSC203
 * Description: Data manager for the beverage shop. Implements BevShopInterface
 * and manages orders, alcohol limits, and price calculations.
 */

public class BevShop implements BevShopInterface {

    private ArrayList<Order> orders;      
    private Order currentOrder;           
    private int numAlcoholInCurrentOrder; 

    public BevShop() {
        orders = new ArrayList<>();
        numAlcoholInCurrentOrder = 0;
    }

    // ----------------------------
    // Validation Methods
    // ----------------------------

    @Override
    public boolean isValidTime(int time) {
        return time >= MIN_TIME && time <= MAX_TIME;
    }

    @Override
    public boolean isValidAge(int age) {
        return age >= MIN_AGE_FOR_ALCOHOL;
    }

    @Override
    public boolean isMaxFruit(int numOfFruits) {
        return numOfFruits > MAX_FRUIT;
    }

    @Override
    public boolean isEligibleForMore() {
        return numAlcoholInCurrentOrder < MAX_ORDER_FOR_ALCOHOL;
    }

    // ----------------------------
    // Order Creation
    // ----------------------------

    @Override
    public void startNewOrder(int time, Day day, String customerName, int customerAge) {
        currentOrder = new Order(time, day, new Customer(customerName, customerAge));
        numAlcoholInCurrentOrder = 0;
        orders.add(currentOrder);
    }

    // ----------------------------
    // Beverage Processing
    // ----------------------------

    @Override
    public void processCoffeeOrder(String bevName, Size size, boolean extraShot, boolean extraSyrup) {
        currentOrder.addNewBeverage(bevName, size, extraShot, extraSyrup);
    }

    @Override
    public void processAlcoholOrder(String bevName, Size size) {
        if (isEligibleForMore()) {
            currentOrder.addNewBeverage(bevName, size);
            numAlcoholInCurrentOrder++;
        }
    }

    @Override
    public void processSmoothieOrder(String bevName, Size size, int numOfFruits, boolean addProtein) {
        currentOrder.addNewBeverage(bevName, size, numOfFruits, addProtein);
    }

    // ----------------------------
    // Order Retrieval
    // ----------------------------

    @Override
    public Order getCurrentOrder() {
        return currentOrder;
    }

    @Override
    public Order getOrderAtIndex(int index) {
        return orders.get(index); // shallow copy as required
    }

    // ----------------------------
    // Required Additional Methods
    // ----------------------------

    @Override
    public int findOrder(int orderNo) {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getOrderNo() == orderNo) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public void sortOrders() {
        for (int i = 0; i < orders.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < orders.size(); j++) {
                if (orders.get(j).compareTo(orders.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }
            Order temp = orders.get(i);
            orders.set(i, orders.get(minIndex));
            orders.set(minIndex, temp);
        }
    }

    @Override
    public double totalOrderPrice(int orderNo) {
        int index = findOrder(orderNo);
        if (index != -1) {
            return orders.get(index).calcOrderTotal();
        }
        return 0;
    }

    // ----------------------------
    // Monthly Summary
    // ----------------------------

    @Override
    public int totalNumOfMonthlyOrders() {
        return orders.size();
    }

    @Override
    public double totalMonthlySale() {
        double sum = 0;
        for (Order o : orders) {
            sum += o.calcOrderTotal();
        }
        return sum;
    }
}
