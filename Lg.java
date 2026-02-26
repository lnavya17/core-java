class Lg {

    static String productType;
    static String modelName;
    static double price;
    static String serialNumber;
    static int warrantyYears;
    static String energyRating;
    static boolean isSmartEnabled;
    static String color;
    static int powerConsumption;
    static String countryOfAssembly;

    public static boolean createProduct(String type, String model, double productPrice, String serial, int warranty, String energy, boolean smart, String pColor, int power, String country) {

        boolean isProductCreated = false;

        boolean isTypeValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isSerialValid = false;
        boolean isWarrantyValid = false;
        boolean isEnergyValid = false;
        boolean isColorValid = false;
        boolean isPowerValid = false;
        boolean isCountryValid = false;

        if (type != null && !type.isEmpty()) {
            productType = type;
            System.out.println("Product Type is valid");
            isTypeValid = true;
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

        if (serial != null && !serial.isEmpty()) {
            serialNumber = serial;
            System.out.println("Serial Number is valid");
            isSerialValid = true;
        }

        if (warranty >= 0) {
            warrantyYears = warranty;
            System.out.println("Warranty period is valid");
            isWarrantyValid = true;
        }

        if (energy != null && !energy.isEmpty()) {
            energyRating = energy;
            System.out.println("Energy Rating is valid");
            isEnergyValid = true;
        }

        if (pColor != null && !pColor.isEmpty()) {
            color = pColor;
            System.out.println("Color is valid");
            isColorValid = true;
        }

        if (power > 0) {
            powerConsumption = power;
            System.out.println("Power consumption value is valid");
            isPowerValid = true;
        }

        if (country != null && !country.isEmpty()) {
            countryOfAssembly = country;
            System.out.println("Country of assembly is valid");
            isCountryValid = true;
        }

        isSmartEnabled = smart;

        if (isTypeValid == true && isModelValid == true && isPriceValid == true && isSerialValid == true && isWarrantyValid == true && isEnergyValid == true && isColorValid == true && isPowerValid == true && isCountryValid == true) {
            isProductCreated = true;
            System.out.println("--- LG Product Registered Successfully ---");
        } else {
            System.out.println("--- LG Product Registration Failed ---");
        }

        return isProductCreated;
    }

    public static void getProductDetails() {
        System.out.println("\n--- LG Electronics Product Details ---");
        System.out.println("Category: " + productType);
        System.out.println("Model: " + modelName);
        System.out.println("Price: " + price);
        System.out.println("Serial No: " + serialNumber);
        System.out.println("Warranty: " + warrantyYears + " Years");
        System.out.println("Energy Rating: " + energyRating);
        System.out.println("Smart ThinQ Support: " + (isSmartEnabled ? "Yes" : "No"));
        System.out.println("Finish: " + color);
        System.out.println("Power: " + powerConsumption + "W");
        System.out.println("Assembled In: " + countryOfAssembly);
    }
}