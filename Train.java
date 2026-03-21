class Train {
    int trainNum;
    String trainName;
    Bogey bogey;
	
	public Train(int trainNum, String trainName, Bogey bogey){
		this.trainNum = trainNum;
		this.trainName = trainName;
		this.bogey = bogey;
	}

    public void getTrainDetails() {
        System.out.println("Train name: " + trainName );
		System.out.println("Train number: "+trainNum);
        this.bogey.getBogeyDetails();
    }
}