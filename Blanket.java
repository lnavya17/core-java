class Blanket { 
	String material; 
	String color; 
	int size; 
	boolean warm;
	int price; 
	double weight;

    Blanket() {
		System.out.println("Default Constructor is invoked");
	}

    Blanket(String material, String color, int size, boolean warm, int price, double weight) {
        this.material = material;
        this.color = color;
        this.size = size;
        this.warm = warm;
        this.price = price;
        this.weight = weight;
		System.out.println("Material:"+material+"  Color:"+color+"  Size:"+size+"  Warm:"+warm+"  Price:"+price+"  Weight:"+weight);
    }

}