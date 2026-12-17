//Q9. Login Security Management System
class LoginSystem {

    String username;
    int attempts = 0;

    static int maxAttempts;

    
    static {
        maxAttempts = 3;
        System.out.println("Security Policy Loaded");
    }

    
    LoginSystem(String name) {
        username = name;
    }

    
    void login(String password) {

        if (!checkEligibility(this)) {
            System.out.println(username + " Account is Locked");
        }
        else if (password.equals("1234")) {
            System.out.println(username + " Login Successful");
            attempts = 0;
        }
        else {
            attempts++;
            System.out.println(username + " Incorrect Password");

            if (attempts == maxAttempts) {
                System.out.println(username + " Account Locked");
            }
        }
    }

    
    static boolean checkEligibility(LoginSystem u) {
        return u.attempts < maxAttempts;
    }
}

public class LoginApplication {
    public static void main(String[] args) {

        LoginSystem u1 = new LoginSystem("Amirtha");
        LoginSystem u2 = new LoginSystem("Priya");
        LoginSystem u3 = new LoginSystem("Kumar");

        System.out.println();

        
        u1.login("1234");

        System.out.println();

        
        u2.login("1111");
        u2.login("2222");
        u2.login("3333");
        u2.login("1234");

        System.out.println();

        
        u3.login("5555");
        u3.login("1234");

        System.out.println();

        
        System.out.println("Amirtha Eligible: " +
                LoginSystem.checkEligibility(u1));

        System.out.println("Priya Eligible: " +
                LoginSystem.checkEligibility(u2));

        System.out.println("Kumar Eligible: " +
                LoginSystem.checkEligibility(u3));
    }
}
