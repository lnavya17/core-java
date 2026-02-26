class Elevator {

    static String elevatorID;
    static int currentFloor;
    static int capacityKg;
    static String maintenanceStatus;
    static boolean isDoorOpen;
    static String manufacturer;
    static int maxFloor;

    public static boolean createElevator(String id, int floor, int capacity, String status, boolean door, String brand, int topFloor) {

        boolean isElevatorCreated = false;

        boolean isIDValid = false;
        boolean isFloorValid = false;
        boolean isCapacityValid = false;
        boolean isStatusValid = false;
        boolean isManufacturerValid = false;
        boolean isMaxFloorValid = false;

        if (id != null && !id.isEmpty()) {
            elevatorID = id;
            System.out.println("Elevator ID is valid");
            isIDValid = true;
        }

        if (floor >= 0) {
            currentFloor = floor;
            System.out.println("Current floor is valid");
            isFloorValid = true;
        }

        if (capacity > 0) {
            capacityKg = capacity;
            System.out.println("Capacity is valid");
            isCapacityValid = true;
        }

        if (status != null && !status.isEmpty()) {
            maintenanceStatus = status;
            System.out.println("Maintenance status is valid");
            isStatusValid = true;
        }

        if (brand != null && !brand.isEmpty()) {
            manufacturer = brand;
            System.out.println("Manufacturer is valid");
            isManufacturerValid = true;
        }

        if (topFloor > 0 && topFloor >= floor) {
            maxFloor = topFloor;
            System.out.println("Max floor is valid");
            isMaxFloorValid = true;
        }

        isDoorOpen = door;

        if (isIDValid == true && isFloorValid == true && isCapacityValid == true && isStatusValid == true && isManufacturerValid == true && isMaxFloorValid == true) {
            isElevatorCreated = true;
            System.out.println("--- Elevator System Initialized Successfully ---");
        } else {
            System.out.println("--- Elevator System Initialization Failed ---");
        }

        return isElevatorCreated;
    }

    public static void getElevatorDetails() {
        System.out.println("\n--- Elevator System Specifications ---");
        System.out.println("Elevator ID: " + elevatorID);
        System.out.println("Current Floor: " + currentFloor);
        System.out.println("Weight Capacity: " + capacityKg + " kg");
        System.out.println("Maintenance Status: " + maintenanceStatus);
        System.out.println("Door Status: " + (isDoorOpen ? "Open" : "Closed"));
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Highest Floor: " + maxFloor);
    }
}