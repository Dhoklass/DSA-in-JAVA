package Basics;
import java.util.*;
public class GraphQuadrantFinder {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print("Enter x: ");
            int x = sc.nextInt();
            System.out.print("Enter y: ");
            int y = sc.nextInt();

            if (x == 0 & y == 0) {
                System.out.println("Origin");
            } else if (x > 0 && y == 0) {
                System.out.println("x-axis");
            } else if (x == 0 && y > 0) {
                System.out.println("y-axis");
            } else if (x > 0 && y > 0) {
                System.out.println("1st Quadrant");
            } else if (x < 0 && y > 0) {
                System.out.println("2nd Quadrant");
            } else if (x < 0 && y < 0) {
                System.out.println("3rd Quadrant");
            } else {
                System.out.println("4th Quadrant");
            }
        }

    }
}
