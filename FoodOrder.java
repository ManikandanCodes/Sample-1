class Food {
    public void showDetails() {
        System.out.println("This is a food item.");
    }
}

class Pizza extends Food {
    @Override
    public void showDetails() {
        System.out.println("Pizza: Cheese Burst, Medium Size, with Extra Toppings.");
    }
}

class Burger extends Food {
    @Override
    public void showDetails() {
        System.out.println("Burger: Chicken Patty, Large Size, with Cheese and Lettuce.");
    }
}

public class FoodOrder {
    public static void main(String[] args) {
        Food myFood;

        myFood = new Pizza();    
        myFood.showDetails();

        myFood = new Burger();  
        myFood.showDetails();
    }
} 


