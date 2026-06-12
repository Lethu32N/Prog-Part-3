public class Login {

    public static boolean checkUserName(String username) {

        if (username == null) {
            return false;
        }

        return username.contains("_")
                && username.length() <= 5;
    }

    public static boolean checkPasswordComplexity(String password) {

        if (password == null || password.length() < 8) {
            return false;
        }

        boolean hasUpper = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        String specialChars =
                "!@#$%^&*()_+-=[]{};':\"\\|,.<>/?";

        for (char c : password.toCharArray()) {

            if (Character.isUpperCase(c)) {
                hasUpper = true;
            }

            if (Character.isDigit(c)) {
                hasNumber = true;
            }

            if (specialChars.indexOf(c) >= 0) {
                hasSpecial = true;
            }
        }

        return hasUpper
                && hasNumber
                && hasSpecial;
    }

    public static boolean checkPhoneNumber(String phone) {

        if (phone == null) {
            return false;
        }

        String p = phone.trim();

        return p.matches("^\\+27\\d{9}$")
                || p.matches("^0\\d{9}$");
    }

    public static String registerUser(
            String username,
            String password,
            String phone) {

        if (!checkUserName(username)) {

            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }

        if (!checkPasswordComplexity(password)) {

            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number and a special character.";
        }

        if (!checkPhoneNumber(phone)) {

            return "Cell phone number incorrectly formatted or does not contain international code.";
        }

        return "User has been registered successfully.";
    }

    public static boolean loginUser(
            String storedUsername,
            String storedPassword,
            String enteredUsername,
            String enteredPassword) {

        if (storedUsername == null
                || storedPassword == null
                || enteredUsername == null
                || enteredPassword == null) {

            return false;
        }

        return storedUsername.trim()
                .equals(enteredUsername.trim())
                && storedPassword.trim()
                .equals(enteredPassword.trim());
    }

    public static String returnLoginStatus(
            boolean loginSuccess,
            String username) {

        if (loginSuccess) {

            return "Welcome "
                    + username
                    + ", it is great to see you again.";
        }

        return "Username or password incorrect, please try again.";
    }
}