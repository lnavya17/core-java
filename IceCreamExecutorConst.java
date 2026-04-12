class IceCreamExecutorConst {
    public static void main(String[] args) {

        Flavour flavour = new Flavour();
        flavour.name = "Chocolate";
        flavour.type = "Dairy";
        flavour.price = 80.0;
        flavour.isAvailable = true;
        flavour.calories = 250;
        flavour.brand = "Amul";

        IceCream iceCream = new IceCream(1, flavour);

        iceCream.getFlavour();
    }
}