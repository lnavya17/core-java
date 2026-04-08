class OnlineExamUserAccount {

    private String name;
    private String email;
    private String password;
    private String confirmPassword;
    private long phoneNumber;
    private String courseName;
    private String examDate;
    private int totalMarks;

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

    public void setCourseName(String courseName){
        this.courseName = courseName;
    }
    public String getCourseName(){
        return this.courseName;
    }

    public void setExamDate(String examDate){
        this.examDate = examDate;
    }
    public String getExamDate(){
        return this.examDate;
    }

    public void setTotalMarks(int totalMarks){
        this.totalMarks = totalMarks;
    }
    public int getTotalMarks(){
        return this.totalMarks;
    }
}