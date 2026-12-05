# SW_DecoratorPattern

# Brewtiful Coffee Shop – Decorator Pattern in Java

## About the Project

Brewtiful Coffee Shop is a simple Java application that demonstrates the **Decorator Design Pattern** through a coffee ordering system.

The program allows customers to customize their black coffee by adding different ingredients, such as milk, sugar, whipped cream, and caramel syrup.

Instead of modifying the original coffee class whenever a new ingredient is added, the program uses decorators to extend the coffee's description and cost dynamically.

## Design Pattern Used

**Decorator Pattern**

The Decorator Pattern is a structural design pattern that allows additional features or behaviors to be added to an object without changing its original class.

In this project, each coffee add-on wraps an existing Coffee object and adds its own description and additional cost.

## Project Structure

| Class | Description |
|---|---|
| `Coffee` | Interface that defines the coffee description and cost methods. |
| `BlackCoffee` | Concrete implementation representing the basic coffee. |
| `CoffeeDecorator` | Abstract decorator that wraps a Coffee object. |
| `Milk` | Adds milk to the coffee. |
| `Sugar` | Adds sugar to the coffee. |
| `WhippedCream` | Adds whipped cream to the coffee. |
| `CaramelSyrup` | Adds caramel syrup to the coffee. |
| `BrewtifulCoffeeShop` | Main class that demonstrates different coffee combinations. |

## Coffee Prices

| Item | Additional Cost |
|---|---:|
| Black Coffee | P100.00 |
| Milk | P40.00 |
| Sugar | P15.00 |
| Whipped Cream | P50.00 |
| Caramel Syrup | P30.00 |

The cost of each order is calculated by combining the base coffee price with the prices of its selected add-ons.

## Example Orders

The program demonstrates four different coffee combinations:

1. **Plain Black Coffee** – P100.00
2. **Black Coffee + Milk** – P140.00
3. **Black Coffee + Milk + Caramel Syrup** – P170.00
4. **Fully Loaded Coffee** – Black Coffee + Milk + Caramel Syrup + Sugar + Whipped Cream – P235.00

## Sample Output

```text
Black Coffee = P100.00
Black Coffee, Milk = P140.00
Black Coffee, Milk, Caramel Syrup = P170.00
Black Coffee, Milk, Caramel Syrup, Sugar, Whipped Cream = P235.00
```

## How to Run

**Prerequisites:**
- Java Development Kit (JDK) installed.
- A Java IDE such as IntelliJ IDEA, Eclipse, or Visual Studio Code, or a terminal.

**Using the terminal:**

1. Clone the repository:

```bash
git clone https://github.com/eoh-navi/SW_DecoratorPattern.git
```

2. Navigate to the project folder:

```bash
cd SW_DecoratorPattern
```

3. Compile the Java files:

```bash
javac *.java
```

4. Run the application:

```bash
java BrewtifulCoffeeShop
```

## Key Concepts Demonstrated

- Interfaces and abstraction
- Inheritance
- Method overriding
- Object composition
- Structural Design Patterns
- Dynamic addition of responsibilities using decorators

## Purpose

This project was created as a practical demonstration of the Decorator Design Pattern using Java. It illustrates how additional features can be added to an existing object without modifying its original implementation.
