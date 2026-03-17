class Dance {
    int danceId;
    String performerName;
    String duration;
    Form form;

    public void getDanceDetails() {
        System.out.println("Dance ID: " + danceId);
        System.out.println("Performer: " + performerName);
        System.out.println("Duration: " + duration);
        this.form.getFormDetails();
        System.out.println("-----------------------------------");
    }
}