package exceptions;

public class E1 {
    static void main(String[] args) {
        int i, j, k = 0;
        i = 10;
        j = 2;    //Exceptions occurs bcoz of this
        //Code is in try    /Mathematical syntax error comes ArithmeticException class
        try {
            k = i / j;
            int[] arr = {1, 2, 3, 4, 5};
            System.out.println(arr[9]);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
            e.printStackTrace();        //Details
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid Array Index");
        }catch(Exception e){
            System.out.println("Something unexpected happened");
        }finally {
            System.out.println(" Execution");
            System.out.println("Turn off DB");
            System.out.println("Turn off Internet");
            System.out.println("Turn off Files");
            System.out.println("Turn off Docker-Kubernetes");

        }
        System.out.println("The value of k is "+k);
    }
    static{
        System.out.println("Start Execution");
        System.out.println("Load DB");
        System.out.println("Load Internet");
        System.out.println("Load Files");
        System.out.println("Load Docker-Kubernetes");
    }
    }