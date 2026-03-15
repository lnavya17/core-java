class PVR {
    String location;
    int screenCount;
    int totalSeats;
    boolean hasImax;
    boolean is4DX;
    double ticketPrice;
    String currentMovie;
    int employeeCount;
    boolean hasFoodCourt;
    String popcornFlavors;
    int soundSystemWatts;
    String projectorType;
    boolean onlineBooking;
    int carParkingCapacity;
    String managerName;
    boolean isAirConditioned;
    int reclineSeatCount;
    double annualRevenueMillions;
    String openingTime;
    boolean memberShipAvailable;

    PVR(String location, int screenCount, int totalSeats, boolean hasImax, boolean is4DX, double ticketPrice, String currentMovie, int employeeCount, boolean hasFoodCourt, String popcornFlavors, int soundSystemWatts, String projectorType, boolean onlineBooking, int carParkingCapacity, String managerName, boolean isAirConditioned, int reclineSeatCount, double annualRevenueMillions, String openingTime, boolean memberShipAvailable) {
        this.location = location;
        this.screenCount = screenCount;
        this.totalSeats = totalSeats;
        this.hasImax = hasImax;
        this.is4DX = is4DX;
        this.ticketPrice = ticketPrice;
        this.currentMovie = currentMovie;
        this.employeeCount = employeeCount;
        this.hasFoodCourt = hasFoodCourt;
        this.popcornFlavors = popcornFlavors;
        this.soundSystemWatts = soundSystemWatts;
        this.projectorType = projectorType;
        this.onlineBooking = onlineBooking;
        this.carParkingCapacity = carParkingCapacity;
        this.managerName = managerName;
        this.isAirConditioned = isAirConditioned;
        this.reclineSeatCount = reclineSeatCount;
        this.annualRevenueMillions = annualRevenueMillions;
        this.openingTime = openingTime;
        this.memberShipAvailable = memberShipAvailable;
    }

    void display() {
        System.out.println("Location: " + location);
        System.out.println("Screen Count: " + screenCount);
        System.out.println("Total Seats: " + totalSeats);
        System.out.println("Has Imax: " + hasImax);
        System.out.println("Is 4DX: " + is4DX);
        System.out.println("Ticket Price: " + ticketPrice);
        System.out.println("Current Movie: " + currentMovie);
        System.out.println("Employee Count: " + employeeCount);
        System.out.println("Has Food Court: " + hasFoodCourt);
        System.out.println("Popcorn Flavors: " + popcornFlavors);
        System.out.println("Sound System Watts: " + soundSystemWatts);
        System.out.println("Projector Type: " + projectorType);
        System.out.println("Online Booking: " + onlineBooking);
        System.out.println("Car Parking Capacity: " + carParkingCapacity);
        System.out.println("Manager Name: " + managerName);
        System.out.println("Is Air Conditioned: " + isAirConditioned);
        System.out.println("Recline Seat Count: " + reclineSeatCount);
        System.out.println("Annual Revenue Millions: " + annualRevenueMillions);
        System.out.println("Opening Time: " + openingTime);
        System.out.println("Membership Available: " + memberShipAvailable);
		System.out.println("----------------------------------");
    }
}