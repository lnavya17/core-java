class TheoBroma {
    String itemName;
    String flavor;
    String category;
    String eggless;
    String topping;
    String size;
    String orderType;
    String chef;
    String delivery;
    String packaging;
    double price;
    double weight;
    double calories;
    double sugar;
    double fat;
    double protein;
    double rating;
    double discount;
    double tax;
    double loyalty;

    public TheoBroma(String itemName) { 
        this(itemName, 900.0); 
    }

    public TheoBroma(String itemName, double price) { 
        this(itemName, price, "Chocolate"); 
    }

    public TheoBroma(String itemName, double price, String flavor) {
        this(itemName, flavor, "Pastry", "No", "Ganache", "Small", "Takeaway", "Chef Pat", "Counter", "Box", price, 0.5, 300.0, 40.0, 15.0, 4.0, 5.0, 5.0, 5.0, 20.0);
    }

    public TheoBroma(String itemName, String flavor, String category, String eggless, String topping, String size, String orderType, String chef, String delivery, String packaging, double price, double weight, double calories, double sugar, double fat, double protein, double rating, double discount, double tax, double loyalty) {
        this.itemName = itemName;
        this.flavor = flavor;
        this.category = category;
        this.eggless = eggless;
        this.topping = topping;
        this.size = size;
        this.orderType = orderType;
        this.chef = chef;
        this.delivery = delivery;
        this.packaging = packaging;
        this.price = price;
        this.weight = weight;
        this.calories = calories;
        this.sugar = sugar;
        this.fat = fat;
        this.protein = protein;
        this.rating = rating;
        this.discount = discount;
        this.tax = tax;
        this.loyalty = loyalty;
    }

    public void display() {
        System.out.println("Item Name: " + itemName);
        System.out.println("Flavor: " + flavor);
        System.out.println("Category: " + category);
        System.out.println("Eggless: " + eggless);
        System.out.println("Topping: " + topping);
        System.out.println("Size: " + size);
        System.out.println("Order Type: " + orderType);
        System.out.println("Chef: " + chef);
        System.out.println("Delivery: " + delivery);
        System.out.println("Packaging: " + packaging);
        System.out.println("Price: " + price);
        System.out.println("Weight: " + weight);
        System.out.println("Calories: " + calories);
        System.out.println("Sugar: " + sugar);
        System.out.println("Fat: " + fat);
        System.out.println("Protein: " + protein);
        System.out.println("Rating: " + rating);
        System.out.println("Discount: " + discount);
        System.out.println("Tax: " + tax);
        System.out.println("Loyalty Points: " + loyalty);
    }
}