class Cassino {
    String location;
    int tableCount;
    boolean entryOpen;

    public void getCassinoDetails() {
        System.out.println("Location: " + location);
        System.out.println("Number of Tables: " + tableCount);
        System.out.println("Status: " + (entryOpen ? "Open for Business" : "Closed"));
    }
}