class Forever24 {

    static String productName;
    static String size;
    static String color;
    static String material;
    static double price;
    static String brand;
    static String category;
    static int stockQuantity;
    static String washingInstructions;
    static double discount;
    static boolean isAvailable;
    static String countryOfOrigin;

    public static boolean createProduct(String name, String pSize, String pColor, String pMaterial, double pPrice, String pBrand, String pCategory, int stock, String wash, double pDiscount, boolean available, String country) {

        boolean isProductCreated = false;

        boolean isNameValid = false;
        boolean isSizeValid = false;
        boolean isColorValid = false;
        boolean isMaterialValid = false;
        boolean isPriceValid = false;
        boolean isBrandValid = false;
        boolean isCategoryValid = false;
        boolean isStockValid = false;
        boolean isWashValid = false;
        boolean isDiscountValid = false;
        boolean isCountryValid = false;

        if (name != null && !name.isEmpty()) {
            productName = name;
            System.out.println("Product Name is valid");
            isNameValid = true;
        }

        if (pSize != null && !pSize.isEmpty()) {
            size = pSize;
            System.out.println("Size is valid");
            isSizeValid = true;
        }

        if (pColor != null && !pColor.isEmpty()) {
            color = pColor;
            System.out.println("Color is valid");
            isColorValid = true;
        }

        if (pMaterial != null && !pMaterial.isEmpty()) {
            material = pMaterial;
            System.out.println("Material is valid");
            isMaterialValid = true;
        }

        if (pPrice > 0) {
            price = pPrice;
            System.out.println("Price is valid");
            isPriceValid = true;
        }

        if (pBrand != null && !pBrand.isEmpty()) {
            brand = pBrand;
            System.out.println("Brand is valid");
            isBrandValid = true;
        }

        if (pCategory != null && !pCategory.isEmpty()) {
            category = pCategory;
            System.out.println("Category is valid");
            isCategoryValid = true;
        }

        if (stock >= 0) {
            stockQuantity = stock;
            System.out.println("Stock is valid");
            isStockValid = true;
        }

        if (wash != null && !wash.isEmpty()) {
            washingInstructions = wash;
            System.out.println("Washing instructions are valid");
            isWashValid = true;
        }

        if (pDiscount >= 0 && pDiscount <= 100) {
            discount = pDiscount;
            System.out.println("Discount is valid");
            isDiscountValid = true;
        }

        if (country != null && !country.isEmpty()) {
            countryOfOrigin = country;
            System.out.println("Country of origin is valid");
            isCountryValid = true;
        }

        isAvailable = available;

        if (isNameValid == true && isSizeValid == true && isColorValid == true && isMaterialValid == true && isPriceValid == true && isBrandValid == true && isCategoryValid == true && isStockValid == true && isWashValid == true && isDiscountValid == true && isCountryValid == true) {
            isProductCreated = true;
            System.out.println("--- Forever24 Product Created Successfully ---");
        } else {
            System.out.println("--- Forever24 Product Creation Failed ---");
        }

        return isProductCreated;
    }

    public static void getProductDetails() {
        System.out.println("\n--- Forever24 Clothing Details ---");
        System.out.println("Product Name: " + productName);
        System.out.println("Size: " + size);
        System.out.println("Color: " + color);
        System.out.println("Material: " + material);
        System.out.println("Price: $" + price);
        System.out.println("Brand: " + brand);
        System.out.println("Category: " + category);
        System.out.println("Stock Quantity: " + stockQuantity);
        System.out.println("Washing Instructions: " + washingInstructions);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Availability: " + (isAvailable ? "In Stock" : "Out of Stock"));
        System.out.println("Origin: " + countryOfOrigin);
    }
}