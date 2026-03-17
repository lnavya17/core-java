class TourismAngadi {
    int bookingId;
    String customerName;
    String travelMode;
    Package packageInfo;

    public void getTourismDetails() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customerName);
        System.out.println("Travel Mode: " + travelMode);
        System.out.println("--- Itinerary Details ---");
        this.packageInfo.getPackageDetails();
        System.out.println("================================");
    }
}