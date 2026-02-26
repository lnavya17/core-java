class Cipla {

    static String medicineName;
    static String dosageForm;
    static String activeIngredient;
    static double price;
    static String expiryDate;
    static int stockQuantity;
    static String storageCondition;
    static boolean isPrescriptionRequired;
    static String manufacturingUnit;

    public static boolean createMedicine(String name, String form, String ingredient, double medPrice, String expiry, int stock, String storage, boolean prescription, String unit) {

        boolean isMedicineCreated = false;

        boolean isNameValid = false;
        boolean isFormValid = false;
        boolean isIngredientValid = false;
        boolean isPriceValid = false;
        boolean isExpiryValid = false;
        boolean isStockValid = false;
        boolean isStorageValid = false;
        boolean isUnitValid = false;

        if (name != null && !name.isEmpty()) {
            medicineName = name;
            System.out.println("Medicine Name is valid");
            isNameValid = true;
        }

        if (form != null && !form.isEmpty()) {
            dosageForm = form;
            System.out.println("Dosage Form is valid");
            isFormValid = true;
        }

        if (ingredient != null && !ingredient.isEmpty()) {
            activeIngredient = ingredient;
            System.out.println("Active Ingredient is valid");
            isIngredientValid = true;
        }

        if (medPrice > 0) {
            price = medPrice;
            System.out.println("Price is valid");
            isPriceValid = true;
        }

        if (expiry != null && !expiry.isEmpty()) {
            expiryDate = expiry;
            System.out.println("Expiry Date is valid");
            isExpiryValid = true;
        }

        if (stock >= 0) {
            stockQuantity = stock;
            System.out.println("Stock Quantity is valid");
            isStockValid = true;
        }

        if (storage != null && !storage.isEmpty()) {
            storageCondition = storage;
            System.out.println("Storage Condition is valid");
            isStorageValid = true;
        }

        if (unit != null && !unit.isEmpty()) {
            manufacturingUnit = unit;
            System.out.println("Manufacturing Unit is valid");
            isUnitValid = true;
        }

        isPrescriptionRequired = prescription;

        if (isNameValid == true && isFormValid == true && isIngredientValid == true && isPriceValid == true && isExpiryValid == true && isStockValid == true && isStorageValid == true && isUnitValid == true) {
            isMedicineCreated = true;
            System.out.println("--- Medicine Registered in Cipla Inventory ---");
        } else {
            System.out.println("--- Medicine Registration Failed ---");
        }

        return isMedicineCreated;
    }

    public static void getMedicineDetails() {
        System.out.println("\n--- Cipla Pharmaceutical Product Details ---");
        System.out.println("Medicine Name: " + medicineName);
        System.out.println("Dosage Form: " + dosageForm);
        System.out.println("Active Ingredient: " + activeIngredient);
        System.out.println("Price: Rs. " + price);
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Stock Available: " + stockQuantity);
        System.out.println("Storage: " + storageCondition);
        System.out.println("Prescription Required: " + (isPrescriptionRequired ? "Yes" : "No"));
        System.out.println("Manufacturing Unit: " + manufacturingUnit);
    }
}