package exceptions;

public class Demo {
    static void main(String[] args) {
        try{
            int balance=2000;
            int withdraw=3000;
            if(withdraw>balance) {
                throw new ArithmeticException("Insufficient Funds");
            }
                System.out.println("Withdrawal Successful");
            }
        catch(ArithmeticException e){
        System.out.println("Caught Exception :"+e.getMessage());
        }
    }
}
