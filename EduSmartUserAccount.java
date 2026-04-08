class EduSmartUserAccount {

    private String name;
    private String email;
    private String password;
    private String confirmPassword;
    private long phoneNumber;
    private String course;
    private String qualification;
    private String institute;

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

    public void setCourse(String course){
        this.course = course;
    }

    public String getCourse(){
        return this.course;
    }

    public void setQualification(String qualification){
        this.qualification = qualification;
    }

    public String getQualification(){
        return this.qualification;
    }

    public void setInstitute(String institute){
        this.institute = institute;
    }

    public String getInstitute(){
        return this.institute;
    }
}