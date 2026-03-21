class Wonderla {
    int ticketId;
    String location;
    String timeSlot;
    LazyPool lazyPool;
	
	public Wonderla(int ticketId, String location, String timeSlot, LazyPool lazyPool){
		this.ticketId = ticketId;
		this.location = location;
		this.timeSlot = timeSlot;
		this.lazyPool = lazyPool;
	}

    public void getWonderlaDetails() {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Branch: " + location);
        System.out.println("Time Slot: " + timeSlot);
        System.out.println("--- Attraction Info ---");
        this.lazyPool.getPoolDetails();
        System.out.println("================================");
    }
}