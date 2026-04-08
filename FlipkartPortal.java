class FlipkartPortal {

    FlipkartUserAccount users[] = new FlipkartUserAccount[19];
    int index;

    public boolean createAccount(FlipkartUserAccount user){

        boolean isAccountCreated = false;
        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isAddressValid = false;
        boolean isProductValid = false;
        boolean isPriceValid = false;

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

        if(user.getAddress() != null && !user.getAddress().isEmpty()){
            isAddressValid = true;
        }

        if(user.getProductName() != null && !user.getProductName().isEmpty()){
            isProductValid = true;
        }

        if(user.getPrice() > 0){
            isPriceValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isAddressValid && isProductValid && isPriceValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
        System.out.println("List of Flipkart Users:");

        for(FlipkartUserAccount user : users){
            if(user != null){
                System.out.println("------------------");
                System.out.println("Name: " + user.getName());
                System.out.println("Email: " + user.getEmail());
                System.out.println("Phone: " + user.getPhoneNumber());
                System.out.println("Address: " + user.getAddress());
                System.out.println("Product: " + user.getProductName());
                System.out.println("Price: " + user.getPrice());
            }
        }
    }
}