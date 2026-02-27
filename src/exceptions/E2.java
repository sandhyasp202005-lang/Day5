package exceptions;

public class E2 {
    static void main(String[] args) {
        int i,j,k=0;
        i=10;
        j=10;
        try{
            k=i/j;
            int[] arr={1,2,3,4,5};
            System.out.println(arr[9]);
        }catch(ArithmeticException|ArrayIndexOutOfBoundsException e){       // from java 1.7 Multi catchblock
            System.out.println("Error");
        }
        System.out.println(k);
    }
}
