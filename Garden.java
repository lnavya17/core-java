class Garden {
    int gardenId;
    Flower flower;

    Garden() {}

    Garden(int gardenId, Flower flower) {
        System.out.println("Constructor is started");
        this.gardenId = gardenId;
        this.flower = flower;
        System.out.println("Constructor is ended");
    }

    public boolean addFlower(Flower flower) {
        boolean isFlowerAdded = false;
        System.out.println("Add Flower Method started:");
        this.flower = flower;
        isFlowerAdded = true;
        System.out.println("Add Flower Method ended:");
        return isFlowerAdded;
    }

    public void getFlower() {
        System.out.println("Flower info:");
        System.out.println("Flower Name: " + flower.name);
        System.out.println("Color: " + flower.color);
        System.out.println("Price: " + flower.price);
        System.out.println("Fragrance: " + flower.fragrance);
        System.out.println("Petal Count: " + flower.petalCount);
        System.out.println("Season: " + flower.season);
    }
}