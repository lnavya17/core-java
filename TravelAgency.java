class TravelAgency{
	private String places[] = new String[17];
	int index;
	
	public boolean addPlace(String place){
		boolean isAdded = false;
		if(place!=null && !place.isEmpty()){
			places[index++] = place;
			isAdded = true;
		}else{
			System.out.println("Enter valid name");
		}
		return isAdded;
	}
	public void getPlaces(){
		for(String p:places){
			System.out.println(p);
		}
	}
}