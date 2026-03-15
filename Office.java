class Office {
    String buildingName;
    int floorNumber;
    double areaSqFt;
    int deskCount;
    boolean hasPantry;
    String location;
    double monthlyRent;
    int employeeCapacity;
    boolean isAcEnabled;
    String internetProvider;
    int meetingRooms;
    boolean hasParking;
    String manager;
    int windowCount;
    double electricityCost;
    boolean hasGym;
    String securityCompany;
    int elevatorsInBuilding;
    boolean isOpenPlan;
    String colorTheme;

    Office(String buildingName, int floorNumber, double areaSqFt, int deskCount, boolean hasPantry, String location, double monthlyRent, int employeeCapacity, boolean isAcEnabled, String internetProvider, int meetingRooms, boolean hasParking, String manager, int windowCount, double electricityCost, boolean hasGym, String securityCompany, int elevatorsInBuilding, boolean isOpenPlan, String colorTheme) {
        this.buildingName = buildingName;
        this.floorNumber = floorNumber;
        this.areaSqFt = areaSqFt;
        this.deskCount = deskCount;
        this.hasPantry = hasPantry;
        this.location = location;
        this.monthlyRent = monthlyRent;
        this.employeeCapacity = employeeCapacity;
        this.isAcEnabled = isAcEnabled;
        this.internetProvider = internetProvider;
        this.meetingRooms = meetingRooms;
        this.hasParking = hasParking;
        this.manager = manager;
        this.windowCount = windowCount;
        this.electricityCost = electricityCost;
        this.hasGym = hasGym;
        this.securityCompany = securityCompany;
        this.elevatorsInBuilding = elevatorsInBuilding;
        this.isOpenPlan = isOpenPlan;
        this.colorTheme = colorTheme;
    }

    void display() {
        System.out.println("Building Name: " + buildingName);
        System.out.println("Floor Number: " + floorNumber);
        System.out.println("Area Sq Ft: " + areaSqFt);
        System.out.println("Desk Count: " + deskCount);
        System.out.println("Has Pantry: " + hasPantry);
        System.out.println("Location: " + location);
        System.out.println("Monthly Rent: " + monthlyRent);
        System.out.println("Employee Capacity: " + employeeCapacity);
        System.out.println("Is Ac Enabled: " + isAcEnabled);
        System.out.println("Internet Provider: " + internetProvider);
        System.out.println("Meeting Rooms: " + meetingRooms);
        System.out.println("Has Parking: " + hasParking);
        System.out.println("Manager: " + manager);
        System.out.println("Window Count: " + windowCount);
        System.out.println("Electricity Cost: " + electricityCost);
        System.out.println("Has Gym: " + hasGym);
        System.out.println("Security Company: " + securityCompany);
        System.out.println("Elevators In Building: " + elevatorsInBuilding);
        System.out.println("Is Open Plan: " + isOpenPlan);
        System.out.println("Color Theme: " + colorTheme);
		System.out.println("---------------------------");
    }
}