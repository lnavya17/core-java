class IRCTCUserAccount {

    private String name;
    private String email;
    private String password;
    private String confirmPassword;
    private long phoneNumber;
    private String trainName;
    private int numberOfTickets;
    private double totalFare;

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return this.name;
    }

    public void setEmail(String email){
        this.email = email;
    }
    public String getEmail(){
        return this.email;
    }

    public void setPassword(String password){
        this.password = password;
    }
    public String getPassword(){
        return this.password;
    }

    public void setConfirmPassword(String confirmPassword){
        this.confirmPassword = confirmPassword;
    }
    public String getConfirmPassword(){
        return this.confirmPassword;
    }

    public void setPhoneNumber(long phoneNumber){
        this.phoneNumber = phoneNumber;
    }
    public long getPhoneNumber(){
        return this.phoneNumber;
    }

    public void setTrainName(String trainName){
        this.trainName = trainName;
    }
    public String getTrainName(){
        return this.trainName;
    }

    public void setNumberOfTickets(int numberOfTickets){
        this.numberOfTickets = numberOfTickets;
    }
    public int getNumberOfTickets(){
        return this.numberOfTickets;
    }

    public void setTotalFare(double totalFare){
        this.totalFare = totalFare;
    }
    public double getTotalFare(){
        return this.totalFare;
    }
}