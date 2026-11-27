package Basics;
import java.util.*;

public class DivisibilityBy3and5 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check it's divisibility by 3 and 5: ");
        int x = sc.nextInt();
        if(x % 5 == 0 && x % 3 == 0){
            System.out.println("Divisible by 5 and 3 both");
        }
        else if(x % 5 == 0){
            System.out.println("Divisible by 5");
        }
        else if(x % 3 == 0){
            System.out.println("Divisible by 3");
        }
        else{
            System.out.println("Number is not divisible by 5 or 3");
        }
    }
}
