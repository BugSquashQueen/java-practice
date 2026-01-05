import java.util.Scanner;


class Main {


    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);

        int attempts = 3;
        String username = "admin";
        int password = 1234;
        String guess;
        int gPassword;

        while (attempts > 0) {
            System.out.println("Please enter your username: ");
             guess = input.nextLine();

            System.out.println("Please enter your password: ");
            gPassword = input.nextInt();
            input.nextLine();

            if ( guess.equals(username) && gPassword == password) {
                System.out.println("Login successful");
                break;
            }
            else {
                attempts--;
                System.out.println("You have " + attempts + " attempts left.");
            }

            if (attempts == 0) {
                System.out.println("Account locked.");
            }
        }

    }






}