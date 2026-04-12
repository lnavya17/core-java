class IceCream {
    int iceCreamId;
    Flavour flavour;

    IceCream() {}

    IceCream(int iceCreamId, Flavour flavour) {
        System.out.println("Constructor is started");
        this.iceCreamId = iceCreamId;
        this.flavour = flavour;
        System.out.println("Constructor is ended");
    }

    public boolean addFlavour(Flavour flavour) {
        boolean isFlavourAdded = false;
        System.out.println("Add Flavour Method started:");
        this.flavour = flavour;
        isFlavourAdded = true;
        System.out.println("Add Flavour Method ended:");
        return isFlavourAdded;
    }

    public void getFlavour() {
        System.out.println("Flavour info:");
        System.out.println("Flavour Name: " + flavour.name);
        System.out.println("Type: " + flavour.type);
        System.out.println("Price: " + flavour.price);
        System.out.println("Is Available: " + flavour.isAvailable);
        System.out.println("Calories: " + flavour.calories);
        System.out.println("Brand: " + flavour.brand);
    }
}