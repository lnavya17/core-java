class Frame {
    String frameMaterial;
    String frameShape;
    String color;
	
	public Frame(String frameMaterial, String frameShape, String color){
		this.frameMaterial = frameMaterial;
		this.frameShape = frameShape;
		this.color = color;
	}

    public void getFrameDetails() {
        System.out.println("Material: " + frameMaterial);
        System.out.println("Shape: " + frameShape);
        System.out.println("Color: " + color);
    }
}