class EventHive {

    EventHiveUserAccount users[] = new EventHiveUserAccount[19];
	int index;

    public boolean createAccount(EventHiveUserAccount user){

        boolean isAccountCreated = false;

        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isEventTypeValid = false;
        boolean isTicketsValid = false;
        boolean isDateValid = false;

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

        if(user.getEventType() != null && !user.getEventType().isEmpty()){
            isEventTypeValid = true;
        }

        if(user.getNumberOfTickets() > 0){
            isTicketsValid = true;
        }

        if(user.getEventDate() != null && !user.getEventDate().isEmpty()){
            isDateValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isEventTypeValid && isTicketsValid && isDateValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
		System.out.println("List of user account:");
		for(EventHiveUserAccount user : users){
			System.out.println("------------------");
			System.out.println("Name: " + user.getName());
			System.out.println("Email: " + user.getEmail());
			System.out.println("Password: " + user.getPassword());
			System.out.println("Confirm Password: " + user.getConfirmPassword());
			System.out.println("Phone Number: " + user.getPhoneNumber());
			System.out.println("Event Type: " + user.getEventType());
			System.out.println("Tickets: " + user.getNumberOfTickets());
			System.out.println("Event Date: " + user.getEventDate());
		}
    }
}