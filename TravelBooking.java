class TravelBooking {

    TravelBookingUserAccount users[] = new TravelBookingUserAccount[19];
    int index;

    public boolean createAccount(TravelBookingUserAccount user){

        boolean isAccountCreated = false;

        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isDestinationValid = false;
        boolean isDateValid = false;
        boolean isPassengerValid = false;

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

        if(user.getDestination() != null && !user.getDestination().isEmpty()){
            isDestinationValid = true;
        }

        if(user.getTravelDate() != null && !user.getTravelDate().isEmpty()){
            isDateValid = true;
        }

        if(user.getNumberOfPassengers() > 0){
            isPassengerValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isDestinationValid && isDateValid && isPassengerValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
        System.out.println("List of Travel Booking users:");
        for(TravelBookingUserAccount user : users){
                System.out.println("------------------");
                System.out.println("Name: " + user.getName());
                System.out.println("Email: " + user.getEmail());
                System.out.println("Password: " + user.getPassword());
                System.out.println("Confirm Password: " + user.getConfirmPassword());
                System.out.println("Phone Number: " + user.getPhoneNumber());
                System.out.println("Destination: " + user.getDestination());
                System.out.println("Travel Date: " + user.getTravelDate());
                System.out.println("Passengers: " + user.getNumberOfPassengers());
        }
    }
}