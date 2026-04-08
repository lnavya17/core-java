class GymFlexUserAccount {

    private String name;
    private String email;
    private String password;
    private String confirmPassword;
    private long phoneNumber;
    private String membershipPlan;
    private int durationInMonths;
    private String trainerName;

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

    public void setMembershipPlan(String membershipPlan){
        this.membershipPlan = membershipPlan;
    }

    public String getMembershipPlan(){
        return this.membershipPlan;
    }

    public void setDurationInMonths(int durationInMonths){
        this.durationInMonths = durationInMonths;
    }

    public int getDurationInMonths(){
        return this.durationInMonths;
    }

    public void setTrainerName(String trainerName){
        this.trainerName = trainerName;
    }

    public String getTrainerName(){
        return this.trainerName;
    }
}