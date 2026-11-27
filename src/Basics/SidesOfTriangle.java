package Basics;
import java.util.*;
public class SidesOfTriangle {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter sides of a triangle a, b and c: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if((a+b) > c && (b+c) > a && (c+a) > b){
            System.out.println("Yes a b and c can be the sides of triangle!");
        }
        else{
            System.out.println("No, a b and c cannot be the sides of triangle!");
        }
    }
}
