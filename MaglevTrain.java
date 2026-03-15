class MaglevTrain {
    int trainId; 
	String line; 
	double gap; 
	int cars; 
	String motor;
    double speed; 
	String city; 
	int stops; 
	double gauge; 
	int capacity;
    String conductor; 
	boolean power;

    MaglevTrain(int trainId) {
        this.trainId = trainId;
        System.out.println("Train ID: " + trainId);
    }

    MaglevTrain(String line) {
        this.line = line;
        System.out.println("Line: " + line);
    }

    MaglevTrain(double gap) {
        this.gap = gap;
        System.out.println("Gap: " + gap);
    }

    MaglevTrain(int cars, String motor) {
        this.cars = cars;
        this.motor = motor;
        System.out.println("Cars: " + cars);
        System.out.println("Motor: " + motor);
    }

    MaglevTrain(double speed, String city, int stops) {
        this.speed = speed;
        this.city = city;
        this.stops = stops;
        System.out.println("Speed: " + speed);
        System.out.println("City: " + city);
        System.out.println("Stops: " + stops);
    }

    MaglevTrain(double gauge, int capacity) {
        this.gauge = gauge;
        this.capacity = capacity;
        System.out.println("Gauge: " + gauge);
        System.out.println("Capacity: " + capacity);
    }

    MaglevTrain(String conductor, boolean power) {
        this.conductor = conductor;
        this.power = power;
        System.out.println("Conductor: " + conductor);
        System.out.println("Power: " + power);
    }
}