    package Basics;
    import java.util.*;

    public class RectangleAreaGreaterThanPerimeter {
        static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter Length of Rectangle: ");
            int l = sc.nextInt();
            System.out.println("Enter Width of Rectangle: ");
            int w = sc.nextInt();

            int area = l*w;
            int perimeter = 2*(l+w);

            if(area > perimeter){
                System.out.printf("Area %d is Greater than perimeter %d", area, perimeter);
            }
            else{
                System.out.printf("Area %d is smaller than perimeter %d", area, perimeter);
            }
        }
    }
