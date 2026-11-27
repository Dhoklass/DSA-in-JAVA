package Basics;

// If a number has nos after decimal, it is not an Integer and is a Double
import java.util.Scanner;

public class IsAnInteger {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a double number to find if it is Integer or not");
        double x = sc.nextDouble();

        int y = (int)x;     // Typecasting - converting double to int

        if(x - y == 0) System.out.println("Is an Integer!");
        else System.out.println("Is not an Integer!");

        // ex - x = 5.4, y = 5, if(x - y == 0) -> if(5.4 - 5 == 0) -> is an Integer,
        // but here 5.4-5 is not 0, it is .4 which is greater than 0, so it is not an Integer
    }
}
