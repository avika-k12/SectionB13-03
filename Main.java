import java.util.*;

public class Main {
    public static void main(String[] args){
        boolean isUsernameAccurate = false;
        boolean usernameRightLength = true;
        boolean usernameStartsWithLetter = false;
        boolean usernameContainsDigit = false;

        boolean isPasswordAccurate = false;
        boolean passwordRightLength = true;
        boolean passwordHasUppercase = false;
        boolean passwordHasLowercase = false;
        boolean passwordNoSpaces = true;

        String username = "";
        String finalUsername = "";

        Scanner scanner = new Scanner(System.in);
        while (!isUsernameAccurate){
            System.out.println("Enter your username: ");
            username = scanner.nextLine();
            if (username.length() > 13){
                System.out.println("Invalid username - too long");
                usernameRightLength = false;
            }
            if (username.length() < 5){
                System.out.println("Invalid username - too short");
                usernameRightLength = false;
            }
            if (username.charAt(0) == 'A' ||
                    username.charAt(0) == 'B' ||
                    username.charAt(0) == 'C' ||
                    username.charAt(0) == 'D' ||
                    username.charAt(0) == 'E' ||
                    username.charAt(0) == 'F' ||
                    username.charAt(0) == 'G' ||
                    username.charAt(0) == 'H' ||
                    username.charAt(0) == 'I' ||
                    username.charAt(0) == 'J' ||
                    username.charAt(0) == 'K' ||
                    username.charAt(0) == 'L' ||
                    username.charAt(0) == 'M' ||
                    username.charAt(0) == 'N' ||
                    username.charAt(0) == 'O' ||
                    username.charAt(0) == 'P' ||
                    username.charAt(0) == 'Q' ||
                    username.charAt(0) == 'R' ||
                    username.charAt(0) == 'S' ||
                    username.charAt(0) == 'T' ||
                    username.charAt(0) == 'U' ||
                    username.charAt(0) == 'V' ||
                    username.charAt(0) == 'W' ||
                    username.charAt(0) == 'X' ||
                    username.charAt(0) == 'Y' ||
                    username.charAt(0) == 'Z' ||
                    username.charAt(0) == 'a' ||
                    username.charAt(0) == 'b' ||
                    username.charAt(0) == 'c' ||
                    username.charAt(0) == 'd' ||
                    username.charAt(0) == 'e' ||
                    username.charAt(0) == 'f'||
                    username.charAt(0) == 'g'||
                    username.charAt(0) == 'h'||
                    username.charAt(0) == 'i'||
                    username.charAt(0) == 'j'||
                    username.charAt(0) == 'k'||
                    username.charAt(0) == 'l'||
                    username.charAt(0) == 'm'||
                    username.charAt(0) == 'n'||
                    username.charAt(0) == 'o'||
                    username.charAt(0) == 'p'||
                    username.charAt(0) == 'q'||
                    username.charAt(0) == 'r'||
                    username.charAt(0) == 's'||
                    username.charAt(0) == 't'||
                    username.charAt(0) == 'u'||
                    username.charAt(0) == 'v'||
                    username.charAt(0) == 'w'||
                    username.charAt(0) == 'x'||
                    username.charAt(0) == 'y'||
                    username.charAt(0) == 'z'){
                usernameStartsWithLetter = true;
            }
            if(!usernameStartsWithLetter){
                System.out.println("Invalid username - doesn't start with a letter");
            }
            for(int i = 0; i < username.length(); i++){
                if (username.charAt(i) == '1' || username.charAt(i) == '2' || username.charAt(i) == '3' || username.charAt(i) == '4' || username.charAt(i) == '5' || username.charAt(i) == '6' || username.charAt(i) == '7' || username.charAt(i) == '8' || username.charAt(i) == '9' || username.charAt(i) == '0'){
                    usernameContainsDigit = true;
                }
            }
            if(!usernameContainsDigit){
                System.out.println("Invalid username - no digits");
            }
            if (usernameRightLength && usernameStartsWithLetter && usernameContainsDigit){
                isUsernameAccurate = true;
                finalUsername = username;
            }
        }
        while (!isPasswordAccurate){
            System.out.println("Enter your password: ");
            String password = scanner.nextLine();
            if(password.length() < 8){
                System.out.println("Invalid password - too short");
                passwordRightLength = false;
            }
            for(int i = 0; i < password.length(); i++){
                if (password.charAt(i) == 'A' || password.charAt(i) == 'B' || password.charAt(i) == 'C' || password.charAt(i) == 'D' || password.charAt(i) == 'E' || password.charAt(i) == 'F' || password.charAt(i) == 'G' || password.charAt(i) == 'H' || password.charAt(i) == 'I' || password.charAt(i) == 'J' || password.charAt(i) == 'K' || password.charAt(i) == 'L' || password.charAt(i) == 'M' || password.charAt(i) == 'N' || password.charAt(i) == 'O' || password.charAt(i) == 'P' || password.charAt(i) == 'Q' || password.charAt(i) == 'R' || password.charAt(i) == 'S' || password.charAt(i) == 'T' || password.charAt(i) == 'U' || password.charAt(i) == 'V' || password.charAt(i) == 'W' || password.charAt(i) == 'X' || password.charAt(i) == 'Y' || password.charAt(i) == 'Z'){
                    passwordHasUppercase = true;
                }
            }
            if(!passwordHasUppercase){
                System.out.println("Invalid password - no uppercase letters");
            }
            for(int i = 0; i < password.length(); i++){
                if (password.charAt(i) == 'a' || password.charAt(i) == 'b' || password.charAt(i) == 'c' || password.charAt(i) == 'd' || password.charAt(i) == 'e' || password.charAt(i) == 'f' || password.charAt(i) == 'g' || password.charAt(i) == 'h' || password.charAt(i) == 'i' || password.charAt(i) == 'j' || password.charAt(i) == 'k' || password.charAt(i) == 'l' || password.charAt(i) == 'm' || password.charAt(i) == 'n' || password.charAt(i) == 'o' || password.charAt(i) == 'p' || password.charAt(i) == 'q' || password.charAt(i) == 'r' || password.charAt(i) == 's' || password.charAt(i) == 't' || password.charAt(i) == 'u' || password.charAt(i) == 'v' || password.charAt(i) == 'w' || password.charAt(i) == 'x' || password.charAt(i) == 'y' || password.charAt(i) == 'z'){
                    passwordHasLowercase = true;
                }
            }
            if(!passwordHasLowercase){
                System.out.println("Invalid password - no lowercase letters");
            }
            for(int i = 0; i < password.length(); i++){
                if (password.charAt(i) == ' '){
                    passwordNoSpaces = false;
                    break;
                }
            }
            if(!passwordNoSpaces){
                System.out.println("Invalid password - there are spaces");
            }
            if(passwordRightLength && passwordHasLowercase && passwordHasUppercase && passwordNoSpaces){
                isPasswordAccurate = true;
            }
        }
        System.out.println("Account created for: <" + finalUsername + ">");
    }
}

