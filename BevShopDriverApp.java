/*
Class: CMSC203
Description: Enumarted type listing beverage categories.
COFFEE, SMOOTHIE, and ALCOHOL
Defines the type for each Beverage instance.
Due: 12/07/2025
I pledge that I have completed the programing 
assignment independely. I have not copied the code from 
any student or any source. I have not given my code
to any student 

Name: Erick Argueta
*/ 


public class BevShopDriverApp {

    public static void main(String[] args) {

        // Create a new beverage shop manager
        BevShop shop = new BevShop();

        /*
         * ----------------------------
         * FIRST ORDER EXAMPLE
         * ----------------------------
         * Customer: John, age 25
         * Day: Monday
         * Time: 12 PM
         */
        shop.startNewOrder(12, Day.MONDAY, "John", 25);

        // Add an alcohol drink (valid because he's 25)
        shop.processAlcoholOrder("Beer", Size.SMALL);

        // Add a medium coffee with extra shot and syrup
        shop.processCoffeeOrder("Latte", Size.MEDIUM, true, true);

        // Add a large smoothie with 2 fruits and protein
        shop.processSmoothieOrder("Berry Blast", Size.LARGE, 2, true);

        // Print total of the first order
        System.out.println("First Order Total: " +
                shop.getCurrentOrder().calcOrderTotal());


        /*
         * ----------------------------
         * SECOND ORDER EXAMPLE
         * ----------------------------
         * Customer: Maria, age 18 (too young for alcohol)
         */
        shop.startNewOrder(15, Day.SATURDAY, "Maria", 18);

        // Try adding alcohol → BevShop prevents it due to age rules
        if (shop.isValidAge(18)) {
            shop.processAlcoholOrder("Wine", Size.LARGE);
        } else {
            System.out.println("Maria is not old enough for alcohol.");
        }

        // Add non-alcohol beverages instead
        shop.processSmoothieOrder("Tropical Mix", Size.MEDIUM, 1, false);
        shop.processCoffeeOrder("Mocha", Size.SMALL, false, true);

        // Print total of the second order
        System.out.println("Second Order Total: " +
                shop.getCurrentOrder().calcOrderTotal());


        /*
         * ----------------------------
         * MONTHLY SALES REPORT
         * ----------------------------
         * Prints all orders + total revenue
         */
        System.out.println("\n----- MONTHLY REPORT -----");
        System.out.println(shop);
    }
}