class WhippedCream extends CoffeeDecorator {
    public WhippedCream(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return getWrappedCoffee().getDescription() + ", Whipped Cream";
    }

    @Override
    public double getCost() {
        return getWrappedCoffee().getCost() + 35.00;
    }
}
