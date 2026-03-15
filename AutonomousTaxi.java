class AutonomousTaxi {
    int taxiId;
    String sensorSuite;
    double distance;
    int battery;
    String city;
    double fair;
    String operator;
    int lidarCount;
    double avgSpeed;
    int seats;
    String status;
    boolean occupied;

    AutonomousTaxi(int taxiId) {
        this.taxiId = taxiId;
        System.out.println("ID: " + taxiId);
    }

    AutonomousTaxi(String sensorSuite) {
        this.sensorSuite = sensorSuite;
        System.out.println("Sensors: " + sensorSuite);
    }

    AutonomousTaxi(double distance) {
        this.distance = distance;
        System.out.println("Dist: " + distance);
    }

    AutonomousTaxi(int battery, String city) {
        this.battery = battery;
        this.city = city;
        System.out.println("Battery: " + battery + " | City: " + city);
    }

    AutonomousTaxi(double fair, String operator, int lidarCount) {
        this.fair = fair;
        this.operator = operator;
        this.lidarCount = lidarCount;
        System.out.println("Fair: " + fair + " | Op: " + operator + " | Lidar: " + lidarCount);
    }

    AutonomousTaxi(double avgSpeed, int seats) {
        this.avgSpeed = avgSpeed;
        this.seats = seats;
        System.out.println("Speed: " + avgSpeed + " | Seats: " + seats);
    }

    AutonomousTaxi(String status, boolean occupied) {
        this.status = status;
        this.occupied = occupied;
        System.out.println("Status: " + status + " | Occupied: " + occupied);
    }
}