class GardenExecutorMethod {
    public static void main(String[] args) {

        Flower flower = new Flower();
        flower.name = "Rose";
        flower.color = "Red";
        flower.price = 20.5;
        flower.fragrance = true;
        flower.petalCount = 32;
        flower.season = "Winter";

        Garden garden = new Garden();
        garden.addFlower(flower);

        garden.getFlower();
    }
}