class Package {
    String destination;
    int durationInDays;
    double costPerPerson;

    public void getPackageDetails() {
        System.out.println("Destination: " + destination);
        System.out.println("Duration: " + durationInDays + " Days / " + (durationInDays - 1) + " Nights");
        System.out.println("Package Cost: ₹" + costPerPerson);
    }
}