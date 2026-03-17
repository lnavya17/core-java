class PeriodicTable {
    int tableId;
    String version; 
    String displayType;
    Element element;

    public void getPeriodicTableDetails() {
        System.out.println("Table ID: " + tableId);
        System.out.println("Standard: " + version);
        System.out.println("Display: " + displayType);
        System.out.println("--- Current Element Focus ---");
        this.element.getElementDetails();
        System.out.println("================================");
    }
}