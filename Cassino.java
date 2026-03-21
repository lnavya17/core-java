class Cassino {
    String location;
    int tableCount;
    boolean entryOpen;
	
	public Cassino(String location, int tableCount, boolean entryOpen){
		this.location = location;
		this.tableCount = tableCount;
		this.entryOpen = entryOpen;
	}

    public void getCassinoDetails() {
        System.out.println("Location: " + location);
        System.out.println("Number of Tables: " + tableCount);
        System.out.println("Status: " + (entryOpen ? "Open for Business" : "Closed"));
    }
}