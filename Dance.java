class Dance {
    int danceId;
    String performerName;
    String duration;
    Form form;
	
	public Dance(int danceId, String performerName, String duration, Form form){
		this.danceId = danceId;
		this.performerName = performerName;
		this. duration = duration;
		this.form = form;
	}

    public void getDanceDetails() {
        System.out.println("Dance ID: " + danceId);
        System.out.println("Performer: " + performerName);
        System.out.println("Duration: " + duration);
        this.form.getFormDetails();
        System.out.println("-----------------------------------");
    }
}