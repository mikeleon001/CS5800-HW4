import org.junit.Test;
import static org.junit.Assert.*;

public class DecoratorPatternTest {
    
    @Test
    public void testBurgerBaseCost() {
        FoodItem burger = new Burger();
        assertEquals(5.99, burger.getCost(), 0.01);
        assertEquals("Burger", burger.getDescription());
    }
    
    @Test
    public void testFriesBaseCost() {
        FoodItem fries = new Fries();
        assertEquals(2.99, fries.getCost(), 0.01);
        assertEquals("Fries", fries.getDescription());
    }
    
    @Test
    public void testHotDogBaseCost() {
        FoodItem hotDog = new HotDog();
        assertEquals(3.99, hotDog.getCost(), 0.01);
        assertEquals("Hot Dog", hotDog.getDescription());
    }
    
    @Test
    public void testBurgerWithCheese() {
        FoodItem burger = new Burger();
        burger = new Cheese(burger);
        
        assertEquals(6.74, burger.getCost(), 0.01);
        assertEquals("Burger, Cheese", burger.getDescription());
    }
    
    @Test
    public void testBurgerWithMultipleToppings() {
        FoodItem burger = new Burger();
        burger = new Cheese(burger);
        burger = new Ketchup(burger);
        burger = new Onions(burger);
        
        assertEquals(7.49, burger.getCost(), 0.01);
        assertEquals("Burger, Cheese, Ketchup, Onions", burger.getDescription());
    }
    
    @Test
    public void testHotDogWithKetchup() {
        FoodItem hotDog = new HotDog();
        hotDog = new Ketchup(hotDog);
        
        assertEquals(4.24, hotDog.getCost(), 0.01);
        assertTrue(hotDog.getDescription().contains("Ketchup"));
    }
    
    @Test
    public void testOrderCalculateTotal() {
        Order order = new Order();
        
        FoodItem burger = new Cheese(new Burger());
        FoodItem fries = new Ketchup(new Fries());
        
        order.addItem(burger);
        order.addItem(fries);
        
        double expectedTotal = 6.74 + 3.24;
        assertEquals(expectedTotal, order.calculateTotal(), 0.01);
    }
    
    @Test
    public void testOrderAddMultipleItems() {
        Order order = new Order();
        
        order.addItem(new Burger());
        order.addItem(new Fries());
        order.addItem(new HotDog());
        
        assertEquals(3, order.getItems().size());
    }
    
    @Test
    public void testLoyaltyDiscountGold() {
        LoyaltyDiscount gold = new LoyaltyDiscount("Gold", 0.15);
        
        double total = 100.00;
        double finalCost = gold.applyDiscount(total);
        
        assertEquals(85.00, finalCost, 0.01);
        assertEquals("Gold", gold.getStatus());
        assertEquals(0.15, gold.getDiscountRate(), 0.01);
    }
    
    @Test
    public void testLoyaltyDiscountSilver() {
        LoyaltyDiscount silver = new LoyaltyDiscount("Silver", 0.10);
        
        double total = 50.00;
        double finalCost = silver.applyDiscount(total);
        
        assertEquals(45.00, finalCost, 0.01);
    }
    
    @Test
    public void testComplexOrder() {
        Order order = new Order();
        
        FoodItem burger = new Burger();
        burger = new Cheese(burger);
        burger = new Ketchup(burger);
        
        FoodItem hotDog = new HotDog();
        hotDog = new Onions(hotDog);
        
        order.addItem(burger);
        order.addItem(hotDog);
        
        double expectedTotal = 6.99 + 4.49;
        assertEquals(expectedTotal, order.calculateTotal(), 0.01);
        
        LoyaltyDiscount discount = new LoyaltyDiscount("Gold", 0.20);
        double finalCost = discount.applyDiscount(order.calculateTotal());
        assertEquals(expectedTotal * 0.80, finalCost, 0.01);
    }
}
