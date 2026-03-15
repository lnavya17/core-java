class DNASequencer {
    int machineId;
    String chemistry;
    double accuracy;
    int readLength;
    String brand;
    double speed;
    String lab;
    int chips;
    double temperature;
    int runtime;
    String operator;
    boolean isCalibrated;

    DNASequencer(int machineId) {
        this.machineId = machineId;
        System.out.println("ID: " + machineId);
    }

    DNASequencer(String chemistry) {
        this.chemistry = chemistry;
        System.out.println("Chem: " + chemistry);
    }

    DNASequencer(double accuracy) {
        this.accuracy = accuracy;
        System.out.println("Acc: " + accuracy);
    }

    DNASequencer(int readLength, String brand) {
        this.readLength = readLength;
        this.brand = brand;
        System.out.println("ReadLen: " + readLength + " | Brand: " + brand);
    }

    DNASequencer(double speed, String lab, int chips) {
        this.speed = speed;
        this.lab = lab;
        this.chips = chips;
        System.out.println("Speed: " + speed + " | Lab: " + lab + " | Chips: " + chips);
    }

    DNASequencer(double temperature, int runtime) {
        this.temperature = temperature;
        this.runtime = runtime;
        System.out.println("Temp: " + temperature + " | Runtime: " + runtime);
    }

    DNASequencer(String operator, boolean isCalibrated) {
        this.operator = operator;
        this.isCalibrated = isCalibrated;
        System.out.println("Op: " + operator + " | Calibrated: " + isCalibrated);
    }
}