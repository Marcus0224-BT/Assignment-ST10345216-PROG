package registration;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
class Login {
    private String storedUsername;
    private String storedPassword;
    private String firstName;
    private String lastName;

    public Login(String username, String password, String firstName, String lastName) {
        this.storedUsername = username;
        this.storedPassword = password;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Validation of Username
    public static boolean checkUserName(String RegUsername) {
        return RegUsername.contains("_") && RegUsername.length() <= 5;
    }

    // Validation ofuh Password
    public static boolean checkPasswordComplexity(String RegPassword) {
        boolean hasMinLength = RegPassword.length() >= 8;
        boolean hasUppercase = RegPassword.matches(".*[A-Z].*");
        boolean hasDigit = RegPassword.matches(".*\\d.*");
        boolean hasSpecialChar = RegPassword.matches(".*[^a-zA-Z0-9].*");

        return hasMinLength && hasUppercase && hasDigit && hasSpecialChar;
    }

    // Validate Cell Number
    public static boolean checkCellPhoneNumber(String cellphoneNum) {
        return cellphoneNum.matches("\\+27\\d{9}");
    }

    // Register User
    public static String registerUser(String firstName, String lastName, String username, String password, String cell) {
        if (!checkUserName(username)) {
            return "Username is not corrrectly formatted, please ensure that your username contains an underscore and is no more than five characters in length";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, capital letter, a number, and a special character";
        }
        if (!checkCellPhoneNumber(cell)) {
            return "Cell Number is incorrectly formatted or does not contain an international code, please correct the number and try again";
        }
        return "Welcome " + firstName + ", " + lastName + " it is great to see you";
    }

    // Login User
    public boolean loginUser(String username, String password) {
        return username.equals(storedUsername) && password.equals(storedPassword);
    }

    // Return Login Status
    public String returnLoginStatus(boolean success) {
        if (success) {
            return "Login successful";
        } else {
            return "Login failed";
        }
    }
}
