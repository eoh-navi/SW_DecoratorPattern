public class BrewtifulCoffeeShop {
    private static void printOrder(Coffee coffee) {
        System.out.printf("%s = P%.2f%n", coffee.getDescription(), coffee.getCost());
    }

    public static void main(String[] args) {
        // Plain Black Coffee
        Coffee order1 = new BlackCoffee();
        printOrder(order1);

        // Black Coffee + Milk
        Coffee order2 = new Milk(new BlackCoffee());
        printOrder(order2);

        // Black Coffee + Milk + Caramel Syrup
        Coffee order3 = new CaramelSyrup(new Milk(new BlackCoffee()));
        printOrder(order3);

        // Fully loaded
        Coffee order4 = new WhippedCream(new Sugar(new CaramelSyrup(new Milk(new BlackCoffee()))));
        printOrder(order4);
    }
}
