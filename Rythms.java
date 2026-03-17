class Rythms {
    int studioId;
    String branchLocation;
    int studentCount;
    MusicInstrument musicInstrument;

    public void getRythmsDetails() {
        System.out.println("Studio ID: " + studioId);
        System.out.println("Branch: " + branchLocation);
        System.out.println("Total Students: " + studentCount);
        System.out.println("--- Equipment Assigned ---");
        this.musicInstrument.getInstrumentDetails();
        System.out.println("================================");
    }
}