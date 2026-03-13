class Racket { 
	String brand; 
	String type; 
	int weight; 
	int price;
	String color; 
	int length; 
	int grip; 
	String material; 
	boolean cover; 
	int rating;

    Racket() {
		System.out.println("Default Constructor is invoked");
	}

    Racket(String brand, String type, int weight, int price, String color, int length, int grip, String material, boolean cover, int rating) {
        this.brand = brand;
        this.type = type;
        this.weight = weight;
        this.price = price;
        this.color = color;
        this.length = length;
        this.grip = grip;
        this.material = material;
        this.cover = cover;
        this.rating = rating;
		System.out.println("Brand:"+brand+"  Type:"+type+"  Weight:"+weight+"  Price:"+price+"  Color:"+color+"  Length:"+length+"  Grip:"+grip+"  Material:"+material+"  Cover:"+cover+"  Rating:"+rating);
    }

}