class Pocket { 
	String clothType; 
	int size; 
	boolean hasZip;

    Pocket() {
		System.out.println("Default Constructor is invoked.");
	}

    Pocket(String clothType, int size, boolean hasZip) {
        this.clothType = clothType;
        this.size = size;
        this.hasZip = hasZip;
		System.out.println("Cloth Type:"+clothType+"  Size:"+size+ "  Has Zip:"+hasZip);
    }

}