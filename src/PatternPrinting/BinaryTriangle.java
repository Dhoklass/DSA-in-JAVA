package PatternPrinting;

public class BinaryTriangle {
    static void main(String[] args) {
        int n = 5;
        for(int i = 1; i<=n; i++){
            for(int j = 1; j <= i; j++){
                if((i+j) % 2 == 0){     // if i+j = even, print 1 else print 0
                    System.out.print("1 ");
                }
                else System.out.print("0 ");
            }
            System.out.println();
        }

        // practice
        int a = 1;
        for(int i = 1; i<=n; i++){
            for(int j = 1; j <= i; j++){
                    System.out.print(a + " ");

                    a+=2;
            }
            a =1;
            System.out.println();
        }
    }
}
