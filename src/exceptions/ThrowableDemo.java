package exceptions;

public class ThrowableDemo {
    static void test() throws Throwable{
        throw new Throwable("Something went wrong");
    }

    static void main(String[] args) {
        try{
        test();
        }catch(Throwable t){
            //Fully qualified name
            System.out.println("Handled:"+t);
            //Only the Message
            System.out.println("Handled:"+t.getMessage());

        }
    }
}
/*
throw new String("error"); ❌
throw new Integer("error"); ❌
throw new Throwable("error"); ✅
throw new Exception("error"); ✅
throw new RuntimeException("error"); ✅
throw new IOException("error"); ✅
 */
