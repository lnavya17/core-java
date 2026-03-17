class Service {
    String serviceName; 
    int durationInMinutes;
    double price;

    public void getServiceDetails() {
        System.out.println("Service: " + serviceName);
        System.out.println("Duration: " + durationInMinutes + " mins");
        System.out.println("Cost: ₹" + price);
    }
}