class MovieMate {

    MovieMateUserAccount users[] = new MovieMateUserAccount[19];
	int index;

    public boolean createAccount(MovieMateUserAccount user){

        boolean isAccountCreated = false;

        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isMovieValid = false;
        boolean isSeatValid = false;
        boolean isTicketsValid = false;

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

        if(user.getMovieName() != null && !user.getMovieName().isEmpty()){
            isMovieValid = true;
        }

        if(user.getSeatType() != null && !user.getSeatType().isEmpty()){
            isSeatValid = true;
        }

        if(user.getNumberOfTickets() > 0){
            isTicketsValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isMovieValid && isSeatValid && isTicketsValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
		System.out.println("List of user account:");
		for(MovieMateUserAccount user : users){
			System.out.println("------------------");
			System.out.println("Name: " + user.getName());
			System.out.println("Email: " + user.getEmail());
			System.out.println("Password: " + user.getPassword());
			System.out.println("Confirm Password: " + user.getConfirmPassword());
			System.out.println("Phone Number: " + user.getPhoneNumber());
			System.out.println("Movie: " + user.getMovieName());
			System.out.println("Seat Type: " + user.getSeatType());
			System.out.println("Tickets: " + user.getNumberOfTickets());
		}
    }
}