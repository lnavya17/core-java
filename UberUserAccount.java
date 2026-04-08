class UberUserAccount {

    private String name;
    private String email;
    private String password;
    private String confirmPassword;
    private long phoneNumber;
    private String pickupLocation;
    private String dropLocation;
    private double fareAmount;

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

    public void setPickupLocation(String pickupLocation){
        this.pickupLocation = pickupLocation;
    }
    public String getPickupLocation(){
        return this.pickupLocation;
    }

    public void setDropLocation(String dropLocation){
        this.dropLocation = dropLocation;
    }
    public String getDropLocation(){
        return this.dropLocation;
    }

    public void setFareAmount(double fareAmount){
        this.fareAmount = fareAmount;
    }
    public double getFareAmount(){
        return this.fareAmount;
    }
}