class Universe{
	private String galaxies[] = new String[17];
	int index;
	
	public boolean addGalaxy(String galaxy){
		boolean isAdded = false;
		if(galaxy!=null && !galaxy.isEmpty()){
			galaxies[index++] = galaxy;
			isAdded = true;
		}else{
			System.out.println("Enter valid name");
		}
		return isAdded;
	}
	public void getGalaxies(){
		for(String g:galaxies){
			System.out.println(g);
		}
	}
}