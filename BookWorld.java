class BookWorld {

    BookWorldUserAccount users[] = new BookWorldUserAccount[19];
	int index;

    public boolean createAccount(BookWorldUserAccount user){

        boolean isAccountCreated = false;

        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isBookValid = false;
        boolean isAuthorValid = false;
        boolean isQuantityValid = false;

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

        if(user.getBookName() != null && !user.getBookName().isEmpty()){
            isBookValid = true;
        }

        if(user.getAuthor() != null && !user.getAuthor().isEmpty()){
            isAuthorValid = true;
        }

        if(user.getQuantity() > 0){
            isQuantityValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isBookValid && isAuthorValid && isQuantityValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
		System.out.println("List of BookWorld user:");
		for(BookWorldUserAccount user : users){
			System.out.println("------------------");
			System.out.println("Name: " + user.getName());
			System.out.println("Email: " + user.getEmail());
			System.out.println("Password: " + user.getPassword());
			System.out.println("Confirm Password: " + user.getConfirmPassword());
			System.out.println("Phone Number: " + user.getPhoneNumber());
			System.out.println("Book Name: " + user.getBookName());
			System.out.println("Author: " + user.getAuthor());
			System.out.println("Quantity: " + user.getQuantity());
		}
    }
}