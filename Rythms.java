class Rythms {
    int studioId;
    String branchLocation;
    int studentCount;
    MusicInstrument musicInstrument;
	
	public Rythms(int studioId,String branchLocation, int studentCount, MusicInstrument musicInstrument){
		this.studioId = studioId;
		this.branchLocation = branchLocation;
		this.studentCount = studentCount;
		this.musicInstrument = musicInstrument;
	}

    public void getRythmsDetails() {
        System.out.println("Studio ID: " + studioId);
        System.out.println("Branch: " + branchLocation);
        System.out.println("Total Students: " + studentCount);
        System.out.println("--- Equipment Assigned ---");
        this.musicInstrument.getInstrumentDetails();
        System.out.println("================================");
    }
}