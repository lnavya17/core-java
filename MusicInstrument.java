class MusicInstrument {
    String instrumentName;
    String type; 
    double rentPricePerDay;

    public void getInstrumentDetails() {
        System.out.println("Instrument: " + instrumentName);
        System.out.println("Type: " + type);
        System.out.println("Daily Rent: ₹" + rentPricePerDay);
    }
}