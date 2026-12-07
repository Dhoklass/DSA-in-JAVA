package Arrays;

public class productOfArray {
    static void main(String[] args) {
        int[] a = {1,2,3,4,5};

        int x = 1;
        for(int i=0; i<a.length; i++){
            x *= a[i];
        }

        for(int i : a){
            System.out.print(i + " ");
        }
        System.out.println("\nProduct of no of elements in Array a is: "+ x);
    }
}
