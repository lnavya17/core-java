class Formula1 {
    int carNumber;
    String teamName;
    String leadDriver;
    Franchise franchise;

    public void getFormula1Details() {
        System.out.println("Team: " + teamName);
        System.out.println("Car Number: #" + carNumber);
        System.out.println("Lead Driver: " + leadDriver);
        // Calling the associated class method
        this.franchise.getFranchiseDetails();
    }
}