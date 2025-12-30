package java_codes;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int myNumber = (int)(Math.random() * 100);
        int userNumber = 0;

        do {
            System.out.print("Guess the number between 1-100 : ");
            userNumber = sc.nextInt();

            if (userNumber == myNumber) {
                System.err.println("WOOHOO... CORRECT NUMBER!!!");
                break;
            } else if (userNumber > myNumber) {
                System.out.println("your guessing number is large");
            } else {
                System.err.println("your guessing number is small");
            }
        } while (userNumber >= 0);

        System.out.print("my number was: ");
        System.out.println(myNumber);
    }
}