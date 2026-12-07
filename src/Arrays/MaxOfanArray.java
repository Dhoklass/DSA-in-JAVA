package Arrays;

public class MaxOfanArray {
    static void main(String[] args) {
        int[] a = {20,35,19,15,16};

        int x = a[0];
        for(int i=0; i<a.length; i++){
            if(x < a[i]) {
                x = a[i];
            }
        }

        System.out.println("Maximum Element in array a is: " + x);


        for(int i : a){
            System.out.print(i + " ");
        }
    }
}
