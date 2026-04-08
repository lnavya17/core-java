class FoodieZoneUserAccount {

    private String name;
    private String email;
    private String password;
    private String confirmPassword;
    private long phoneNumber;
    private String deliveryAddress;
    private String preferredCuisine;
    private String membershipType;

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

    public void setDeliveryAddress(String deliveryAddress){
        this.deliveryAddress = deliveryAddress;
    }

    public String getDeliveryAddress(){
        return this.deliveryAddress;
    }

    public void setPreferredCuisine(String preferredCuisine){
        this.preferredCuisine = preferredCuisine;
    }

    public String getPreferredCuisine(){
        return this.preferredCuisine;
    }

    public void setMembershipType(String membershipType){
        this.membershipType = membershipType;
    }

    public String getMembershipType(){
        return this.membershipType;
    }
}