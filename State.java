class State{
	private String highwayNames[] = new String[9];
	int index;
	
	public boolean addHighway(String highway){
		boolean isAdded = false;
		if(highway!=null && !highway.isEmpty()){
			highwayNames[index++] = highway;
			isAdded = true;
		}else{
			System.out.println("Enter valid name");
		}
		return isAdded;
	}
	public void getHighways(){
		for(String h:highwayNames){
			System.out.println(h);
		}
	}
}