class Food {

    static String foodName;
    static double price;
    static String category;
    static int calories;
    static boolean isVegetarian;
    static String rating;

    public static boolean createFood(String name, double foodPrice, String foodCategory, int cal, boolean veg, String foodRating) {

        boolean isFoodCreated = false;

        boolean isNameValid = false;
        boolean isPriceValid = false;
        boolean isCategoryValid = false;
        boolean isCaloriesValid = false;
        boolean isRatingValid = false;

        if (name != null && !name.isEmpty()) {
            foodName = name;
            System.out.println("Food name is valid");
            isNameValid = true;
        }

        if (foodPrice > 0) {
            price = foodPrice;
            System.out.println("Price is valid");
            isPriceValid = true;
        }

        if (foodCategory != null && !foodCategory.isEmpty()) {
            category = foodCategory;
            System.out.println("Category is valid");
            isCategoryValid = true;
        }

        if (cal > 0) {
            calories = cal;
            System.out.println("Calories are valid");
            isCaloriesValid = true;
        }

        if (foodRating != null && !foodRating.isEmpty()) {
            rating = foodRating;
            System.out.println("Rating is valid");
            isRatingValid = true;
        }

        isVegetarian = veg;

        if (isNameValid == true && isPriceValid == true && isCategoryValid == true && isCaloriesValid == true && isRatingValid == true) {
            isFoodCreated = true;
            System.out.println("--- Food Item Created Successfully ---");
        } else {
            System.out.println("--- Food Item Creation Failed ---");
        }

        return isFoodCreated;
    }

    public static void getFoodDetails() {
        System.out.println("\n--- Food Item Details ---");
        System.out.println("Name: " + foodName);
        System.out.println("Price: Rs. " + price);
        System.out.println("Category: " + category);
        System.out.println("Calories: " + calories + " kcal");
        System.out.println("Vegetarian: " + (isVegetarian ? "Yes" : "No"));
        System.out.println("Customer Rating: " + rating);
    }
}