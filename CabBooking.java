class CabBooking {

    CabBookingUserAccount users[] = new CabBookingUserAccount[19];
    int index;

    public boolean createAccount(CabBookingUserAccount user){

        boolean isAccountCreated = false;
        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isPickupValid = false;
        boolean isDropValid = false;
        boolean isCabValid = false;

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

        if(user.getPickupLocation() != null && !user.getPickupLocation().isEmpty()){
            isPickupValid = true;
        }

        if(user.getDropLocation() != null && !user.getDropLocation().isEmpty()){
            isDropValid = true;
        }

        if(user.getCabType() != null && !user.getCabType().isEmpty()){
            isCabValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isPickupValid && isDropValid && isCabValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
        System.out.println("List of Cab Booking users:");
        for(CabBookingUserAccount user : users){
            if(user != null){
                System.out.println("------------------");
                System.out.println("Name: " + user.getName());
                System.out.println("Email: " + user.getEmail());
				System.out.println("Password: " + user.getPassword());
				System.out.println("Confirm Password : " + user.getConfirmPassword());
                System.out.println("Phone: " + user.getPhoneNumber());
                System.out.println("Pickup: " + user.getPickupLocation());
                System.out.println("Drop: " + user.getDropLocation());
                System.out.println("Cab Type: " + user.getCabType());
            }
        }
    }
}