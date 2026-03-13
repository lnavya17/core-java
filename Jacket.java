class Jacket { 
	String brand; 
	String color; 
	int size; 
	boolean waterproof;
	int price;

    Jacket() {
		System.out.println("Default Constructor is invoked.");
	}

    Jacket(String brand, String color, int size, boolean waterproof, int price) {
        this.brand = brand;
        this.color = color;
        this.size = size;
        this.waterproof = waterproof;
        this.price = price;
		System.out.println("Brand:"+brand+" Color:"+color+" Size:"+size+ " WaterProof:" +waterproof+" Price"+price);
    }

}