class Netflix{
	private String seriesNames[] = new String[19];
	int index;
	
	public boolean addSeries(String seriesName){
		boolean isSeriesAdded = false;
		if(seriesName != null && !seriesName.isEmpty()){
			seriesNames[index] = seriesName;
			index++;
			isSeriesAdded = true;
		}else{
			System.out.println("Enter valid app name");
		}
		return isSeriesAdded;
	}
	
	public void getSeries(){
		for(String seriesName: seriesNames){
			System.out.println(seriesName);
		}
	}
}