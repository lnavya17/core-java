class Helmet { 
	String brand; 
	String color; 
	int size;

    Helmet() {
		System.out.println("Default Constructor is invoked");
	}

    Helmet(String brand, String color, int size) {
        this.brand = brand;
        this.color = color;
        this.size = size;
		System.out.println("Brand:"+brand+"  Color:"+color+"  Size:"+size);
    }

}