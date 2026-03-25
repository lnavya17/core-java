class Meesho{
	private String productNames[] = new String[26];
	int index;
	
	public boolean addProductName(String product){
		boolean isProductAdded =false;
		if(product != null && !product.isEmpty()){
			productNames[index] = product;
			index++;
			isProductAdded = true;
		}else{
			System.out.println("Channel name is not valid");
		}
		return isProductAdded;
	}
	
	public void getProducts(){
		for(String product:productNames){
			System.out.println(product);
		}
	}
}