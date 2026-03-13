class Ant { 
	String type; 
	String color; 
	int legs;

    Ant() {
		System.out.println("Default Constructor is invoked.");
	}

    Ant(String type, String color, int legs) {
        this.type = type;
        this.color = color;
        this.legs = legs;
		System.out.println("Type:"+type+" Color:"+color+" legs:"+legs);
    }

}