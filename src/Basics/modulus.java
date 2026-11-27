package Basics;

import java.util.Scanner;

public class modulus {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find it's modulus: ");
        int x = sc.nextInt();
//        if(x >=0){
//            System.out.println(x);
//        }
//        else{
//            System.out.println(-x);
//        }
        // OR

        if(x < 0 ){
            x = -x;
        }
        System.out.println(x);
    }
}
