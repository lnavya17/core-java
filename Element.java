class Element {
    String elementName;
    int atomicNumber;
    double atomicWeight;
	
	public Element(String elementName, int atomicNumber, double atomicWeight){
		this.elementName = elementName;
		this.atomicNumber = atomicNumber;
		this.atomicWeight = atomicWeight;
	}

    public void getElementDetails() {
        System.out.println("Element: " + elementName);
        System.out.println("Atomic Number: " + atomicNumber);
        System.out.println("AtElementomic Weight: " + atomicWeight + " u");
    }
}