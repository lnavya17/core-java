class HotelBooking {

    HotelBookingUserAccount users[] = new HotelBookingUserAccount[19];
    int index;

    public boolean createAccount(HotelBookingUserAccount user){

        boolean isAccountCreated = false;

        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isHotelValid = false;
        boolean isRoomValid = false;
        boolean isDaysValid = false;

        if(user.getName() != null && !user.getName().isEmpty()){
            isNameValid = true;
        }

        if(user.getEmail() != null && !user.getEmail().isEmpty()){
            isEmailValid = true;
        }

        if(user.getPassword() != null && !user.getPassword().isEmpty()){
            isPasswordValid = true;
        }

        if(user.getConfirmPassword() != null && !user.getConfirmPassword().isEmpty()){
            isConfirmValid = true;
        }

        if(user.getPhoneNumber() > 0){
            isPhoneValid = true;
        }

        if(user.getHotelName() != null && !user.getHotelName().isEmpty()){
            isHotelValid = true;
        }

        if(user.getRoomType() != null && !user.getRoomType().isEmpty()){
            isRoomValid = true;
        }

        if(user.getNumberOfDays() > 0){
            isDaysValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isHotelValid && isRoomValid && isDaysValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
        System.out.println("List of Hotel Booking users:");
        for(HotelBookingUserAccount user : users){
                System.out.println("------------------");
                System.out.println("Name: " + user.getName());
                System.out.println("Email: " + user.getEmail());
                System.out.println("Phone: " + user.getPhoneNumber());
                System.out.println("Hotel: " + user.getHotelName());
                System.out.println("Room Type: " + user.getRoomType());
                System.out.println("Days: " + user.getNumberOfDays());
        }
    }
}