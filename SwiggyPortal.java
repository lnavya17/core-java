class SwiggyPortal {

    SwiggyUserAccount users[] = new SwiggyUserAccount[19];
    int index;

    public boolean createAccount(SwiggyUserAccount user) {

        boolean isAccountCreated = false;
        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isAddressValid = false;
        boolean isRestaurantValid = false;
        boolean isAmountValid = false;

        if (user.getName() != null && !user.getName().isEmpty()) {
            isNameValid = true;
        }

        if (user.getEmail() != null && !user.getEmail().isEmpty()) {
            isEmailValid = true;
        }

        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            isPasswordValid = true;
        }

        if (user.getConfirmPassword() != null && !user.getConfirmPassword().isEmpty()) {
            isConfirmValid = true;
        }

        if (user.getPhoneNumber() > 0) {
            isPhoneValid = true;
        }

        if (user.getAddress() != null && !user.getAddress().isEmpty()) {
            isAddressValid = true;
        }

        if (user.getRestaurantName() != null && !user.getRestaurantName().isEmpty()) {
            isRestaurantValid = true;
        }

        if (user.getOrderAmount() > 0) {
            isAmountValid = true;
        }

        if (isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
            isPhoneValid && isAddressValid && isRestaurantValid && isAmountValid) {

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo() {
        System.out.println("List of Swiggy Users:");

        for (SwiggyUserAccount user : users) {
            if (user != null) {
                System.out.println("------------------");
                System.out.println("Name: " + user.getName());
                System.out.println("Email: " + user.getEmail());
                System.out.println("Phone: " + user.getPhoneNumber());
                System.out.println("Address: " + user.getAddress());
                System.out.println("Restaurant: " + user.getRestaurantName());
                System.out.println("Order Amount: " + user.getOrderAmount());
            }
        }
    }
}