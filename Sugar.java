class Sugar extends CoffeeDecorator {
    public Sugar(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return getWrappedCoffee().getDescription() + ", Sugar";
    }

    @Override
    public double getCost() {
        return getWrappedCoffee().getCost() + 15.00;
    }
}
