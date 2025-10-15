// Decorator Structural Design Pattern - Restaurant Order System

import java.util.ArrayList;
import java.util.List;

interface FoodItem {
    String getDescription();
    double getCost();
    void printItemizedCost();
}

class Burger implements FoodItem {
    @Override
    public String getDescription() {
        return "Burger";
    }
    
    @Override
    public double getCost() {
        return 5.99;
    }

    @Override
    public void printItemizedCost() {
        System.out.printf("  Burger (base): $%.2f%n", getCost());
    }
}

class Fries implements FoodItem {
    @Override
    public String getDescription() {
        return "Fries";
    }
    
    @Override
    public double getCost() {
        return 2.99;
    }

    @Override
    public void printItemizedCost() {
        System.out.printf("  Fries (base): $%.2f%n", getCost());
    }
}

class HotDog implements FoodItem {
    @Override
    public String getDescription() {
        return "Hot Dog";
    }
    
    @Override
    public double getCost() {
        return 3.99;
    }

    @Override
    public void printItemizedCost() {
        System.out.printf("  Hot Dog (base): $%.2f%n", getCost());
    }
}


abstract class ToppingDecorator implements FoodItem {
    protected FoodItem foodItem;
    
    public ToppingDecorator(FoodItem foodItem) {
        this.foodItem = foodItem;
    }
    
    @Override
    public String getDescription() {
        return foodItem.getDescription();
    }
    
    @Override
    public double getCost() {
        return foodItem.getCost();
    }

    @Override
    public void printItemizedCost() {
        foodItem.printItemizedCost();
    }
}


class Cheese extends ToppingDecorator {
    public Cheese(FoodItem foodItem) {
        super(foodItem);
    }
    
    @Override
    public String getDescription() {
        return foodItem.getDescription() + ", Cheese";
    }
    
    @Override
    public double getCost() {
        return foodItem.getCost() + 0.75;
    }

    @Override
    public void printItemizedCost() {
        foodItem.printItemizedCost();
        System.out.printf("    + Cheese: $%.2f%n", 0.75);
    }
}

class Ketchup extends ToppingDecorator {
    public Ketchup(FoodItem foodItem) {
        super(foodItem);
    }
    
    @Override
    public String getDescription() {
        return foodItem.getDescription() + ", Ketchup";
    }
    
    @Override
    public double getCost() {
        return foodItem.getCost() + 0.25;
    }

    @Override
    public void printItemizedCost() {
        foodItem.printItemizedCost();
        System.out.printf("    + Ketchup: $%.2f%n", 0.25);
    }
}

class Onions extends ToppingDecorator {
    public Onions(FoodItem foodItem) {
        super(foodItem);
    }
    
    @Override
    public String getDescription() {
        return foodItem.getDescription() + ", Onions";
    }
    
    @Override
    public double getCost() {
        return foodItem.getCost() + 0.50;
    }

    @Override
    public void printItemizedCost() {
        foodItem.printItemizedCost();
        System.out.printf("    + Onions: $%.2f%n", 0.50);
    }
}


class Order {
    private List<FoodItem> items;
    
    public Order() {
        this.items = new ArrayList<>();
    }
    
    public void addItem(FoodItem item) {
        items.add(item);
    }
    
    public double calculateTotal() {
        double total = 0;
        for (FoodItem item : items) {
            total += item.getCost();
        }
        return total;
    }
    
    public void displayOrder() {
        System.out.println("\n--- Order Details ---");
        int itemNumber = 1;
        for (FoodItem item : items) {
            System.out.printf("\nItem %d: %s%n", itemNumber++, item.getDescription());
            item.printItemizedCost();
            System.out.printf("  Item Total: $%.2f%n", item.getCost());
        }
        System.out.printf("Subtotal: $%.2f%n", calculateTotal());
    }
    
    public List<FoodItem> getItems() {
        return items;
    }
}


class LoyaltyDiscount {
    private String status;
    private double discountRate;
    
    public LoyaltyDiscount(String status, double discountRate) {
        this.status = status;
        this.discountRate = discountRate;
    }
    
    public double applyDiscount(double totalCost) {
        double discount = totalCost * discountRate;
        double finalCost = totalCost - discount;
        System.out.printf("Loyalty Status: %s (%.0f%% discount)%n", status, discountRate * 100);
        System.out.printf("Discount Applied: -$%.2f%n", discount);
        System.out.printf("Final Total: $%.2f%n", finalCost);
        return finalCost;
    }
    
    public String getStatus() {
        return status;
    }
    
    public double getDiscountRate() {
        return discountRate;
    }
}


public class DecoratorPatternDemo {
    public static void main(String[] args) {
        System.out.println("=== Restaurant Order System ===\n");
        
        Order order = new Order();
        
        FoodItem burger = new Burger();
        burger = new Cheese(burger);
        burger = new Ketchup(burger);
        order.addItem(burger);
        
        FoodItem fries = new Fries();
        fries = new Ketchup(fries);
        order.addItem(fries);
        
        FoodItem hotDog = new HotDog();
        hotDog = new Cheese(hotDog);
        hotDog = new Ketchup(hotDog);
        hotDog = new Onions(hotDog);
        order.addItem(hotDog);
        
        order.displayOrder();
        

        System.out.println();
        LoyaltyDiscount goldMember = new LoyaltyDiscount("Gold Member", 0.15);
        goldMember.applyDiscount(order.calculateTotal());
        
        System.out.println("\n=== Another Order Example ===");
        
        Order order2 = new Order();
        
        FoodItem simpleBurger = new Cheese(new Burger());
        order2.addItem(simpleBurger);
        
        order2.displayOrder();
        System.out.println();
        LoyaltyDiscount silverMember = new LoyaltyDiscount("Silver Member", 0.10);
        silverMember.applyDiscount(order2.calculateTotal());
    }
}
