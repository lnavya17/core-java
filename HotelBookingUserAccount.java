class HotelBookingUserAccount {

    private String name;
    private String email;
    private String password;
    private String confirmPassword;
    private long phoneNumber;
    private String hotelName;
    private String roomType;
    private int numberOfDays;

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

    public void setHotelName(String hotelName){
        this.hotelName = hotelName;
    }
    public String getHotelName(){
        return this.hotelName;
    }

    public void setRoomType(String roomType){
        this.roomType = roomType;
    }
    public String getRoomType(){
        return this.roomType;
    }

    public void setNumberOfDays(int numberOfDays){
        this.numberOfDays = numberOfDays;
    }
    public int getNumberOfDays(){
        return this.numberOfDays;
    }
}