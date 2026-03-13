class Bucket { 
	String material; 
	String color; 
	int capacity; 
	boolean hasHandle; 
	int price;

    Bucket() {
		System.out.println("Default Constructor is invoked");
	}

    Bucket(String material, String color, int capacity, boolean hasHandle, int price) {
        this.material = material;
        this.color = color;
        this.capacity = capacity;
        this.hasHandle = hasHandle;
        this.price = price;
		System.out.println("Material:"+material+" Color:"+color+" Capacity:"+capacity+" Has Handle:"+hasHandle+" Price:"+price);
    }

}