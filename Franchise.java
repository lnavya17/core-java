class Franchise {
    String ownerName;
    int budgetInMillions;
    String engineSupplier;

    public void getFranchiseDetails() {
        System.out.println("Franchise Owner: " + ownerName);
        System.out.println("Annual Budget: $" + budgetInMillions + "M");
        System.out.println("Engine Supplier: " + engineSupplier);
        System.out.println("-----------------------------------");
    }
}