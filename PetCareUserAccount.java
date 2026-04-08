class PetCareUserAccount {

    private String name;
    private String email;
    private String password;
    private String confirmPassword;
    private long phoneNumber;
    private String petType;
    private String petName;
    private int petAge;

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

    public void setPetType(String petType){
        this.petType = petType;
    }

    public String getPetType(){
        return this.petType;
    }

    public void setPetName(String petName){
        this.petName = petName;
    }

    public String getPetName(){
        return this.petName;
    }

    public void setPetAge(int petAge){
        this.petAge = petAge;
    }

    public int getPetAge(){
        return this.petAge;
    }
}