class Girias {

    static String applianceType;
    static String brand;
    static String modelName;
    static double price;
    static int warrantyMonths;
    static String color;
    static String energyRating;
    static int stockQuantity;
    static boolean isHomeDeliveryAvailable;
    static double discountPercentage;

    public static boolean createInventory(String type, String applianceBrand, String model, double productPrice, int warranty, String applianceColor, String energy, int stock, boolean delivery, double discount) {

        boolean isInventoryCreated = false;

        boolean isTypeValid = false;
        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isWarrantyValid = false;
        boolean isColorValid = false;
        boolean isEnergyValid = false;
        boolean isStockValid = false;
        boolean isDiscountValid = false;

        if (type != null && !type.isEmpty()) {
            applianceType = type;
            System.out.println("Appliance Type is valid");
            isTypeValid = true;
        }

        if (applianceBrand != null && !applianceBrand.isEmpty()) {
            brand = applianceBrand;
            System.out.println("Brand is valid");
            isBrandValid = true;
        }

        if (model != null && !model.isEmpty()) {
            modelName = model;
            System.out.println("Model Name is valid");
            isModelValid = true;
        }

        if (productPrice > 0) {
            price = productPrice;
            System.out.println("Price is valid");
            isPriceValid = true;
        }

        if (warranty >= 0) {
            warrantyMonths = warranty;
            System.out.println("Warranty period is valid");
            isWarrantyValid = true;
        }

        if (applianceColor != null && !applianceColor.isEmpty()) {
            color = applianceColor;
            System.out.println("Color is valid");
            isColorValid = true;
        }

        if (energy != null && !energy.isEmpty()) {
            energyRating = energy;
            System.out.println("Energy Rating is valid");
            isEnergyValid = true;
        }

        if (stock >= 0) {
            stockQuantity = stock;
            System.out.println("Stock quantity is valid");
            isStockValid = true;
        }

        if (discount >= 0.0 && discount <= 100.0) {
            discountPercentage = discount;
            System.out.println("Discount percentage is valid");
            isDiscountValid = true;
        }

        isHomeDeliveryAvailable = delivery;

        if (isTypeValid == true && isBrandValid == true && isModelValid == true && isPriceValid == true && isWarrantyValid == true && isColorValid == true && isEnergyValid == true && isStockValid == true && isDiscountValid == true) {
            isInventoryCreated = true;
            System.out.println("--- Appliance Added to Girias Inventory ---");
        } else {
            System.out.println("--- Inventory Registration Failed ---");
        }

        return isInventoryCreated;
    }

    public static void getInventoryDetails() {
        System.out.println("\n--- Girias Appliance Details ---");
        System.out.println("Type: " + applianceType);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + modelName);
        System.out.println("Price: Rs. " + price);
        System.out.println("Warranty: " + warrantyMonths + " Months");
        System.out.println("Color: " + color);
        System.out.println("Energy Rating: " + energyRating);
        System.out.println("Available Stock: " + stockQuantity);
        System.out.println("Home Delivery: " + (isHomeDeliveryAvailable ? "Yes" : "No"));
        System.out.println("Discount: " + discountPercentage + "%");
    }
}