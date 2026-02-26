class PS5 {
    
    static String modelName;         
    static int storageCapacity;       
    static String color;
    static String firmwareVersion;
    static String currentGame;        
    static int controllerBattery;     
    static String resolution;         
    static String psPlusTier;         
    static String connectivity;       
    

    public static boolean createPS5(String model, int storage, String clr, String firmware, String game, int battery, String res, String tier, String connect) {
        
        boolean isPS5Created = false;
        
        // Validation Flags
        boolean isModelValid = false;
        boolean isStorageValid = false;
        boolean isColorValid = false;
        boolean isFirmwareValid = false;
        boolean isGameValid = false;
        boolean isBatteryValid = false;
        boolean isResolutionValid = false;
        boolean isTierValid = false;
        boolean isConnectValid = false;

        // Validation Logic
        if (model != null && !model.isEmpty()) {
            modelName = model;
            System.out.println("Model Name is valid");
            isModelValid = true;
        }

        if (storage > 0) {
            storageCapacity = storage;
            System.out.println("Storage Capacity is valid");
            isStorageValid = true;
        }

        if (clr != null && !clr.isEmpty()) {
            color = clr;
            System.out.println("Color is valid");
            isColorValid = true;
        }

        if (firmware != null && !firmware.isEmpty()) {
            firmwareVersion = firmware;
            System.out.println("Firmware version is valid");
            isFirmwareValid = true;
        }

        if (game != null && !game.isEmpty()) {
            currentGame = game;
            System.out.println("Current Game is valid");
            isGameValid = true;
        }

        if (battery >= 0 && battery <= 100) {
            controllerBattery = battery;
            System.out.println("Battery level is valid");
            isBatteryValid = true;
        }

        if (res != null && !res.isEmpty()) {
            resolution = res;
            System.out.println("Resolution is valid");
            isResolutionValid = true;
        }

        if (tier != null && !tier.isEmpty()) {
            psPlusTier = tier;
            System.out.println("PS Plus Tier is valid");
            isTierValid = true;
        }

        if (connect != null && !connect.isEmpty()) {
            connectivity = connect;
            System.out.println("Connectivity is valid");
            isConnectValid = true;
        }

        

       
        if (isModelValid==true && isStorageValid==true && isColorValid==true && isFirmwareValid==true && isGameValid==true && isBatteryValid==true && isResolutionValid==true && isTierValid==true&& isConnectValid==true) {
            isPS5Created = true;
            System.out.println("--- PS5 Configuration Successful ---");
        } else {
            System.out.println("--- PS5 Configuration Failed: Missing Data ---");
        }

        return isPS5Created;
    }

    public static void getPS5Details() {
        System.out.println("\n--- PlayStation 5 System Specifications ---");
        System.out.println("Model: " + modelName);
        System.out.println("Storage: " + storageCapacity + " GB");
        System.out.println("Color: " + color);
        System.out.println("Firmware: " + firmwareVersion);
        System.out.println("Current Game: " + currentGame);
        System.out.println("Controller Battery: " + controllerBattery + "%");
        System.out.println("Max Resolution: " + resolution);
        System.out.println("PS Plus Tier: " + psPlusTier);
        System.out.println("Connectivity: " + connectivity);
        
    }
}