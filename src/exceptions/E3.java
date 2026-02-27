package exceptions;
//user-defined expectations using throw keyword
public class E3 {
    static void checkAge(int age) {
        if (age >= 18) {
            System.out.println("Eligable-Acces Granted");
        } else {
            throw new RuntimeException("Not Eligible-Acces Denied");
        }
    }

    static void main(String[] args) {
        checkAge(15);
    }
}

