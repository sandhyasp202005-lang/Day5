package threads;

public class SafeBankAccount {
    int balance=1000;
    //Make sures any one thread can access withdraw i.e,one after the other
   synchronized void withdraw(int amount){
        balance -= amount;
    }
    public static void main(String[] args)throws InterruptedException{
        BankAccount acc=new BankAccount();
        Thread t1=new Thread(()->acc.withdraw(500));
        Thread t2=new Thread(()->acc.withdraw(500));
        t1.start();
        t2.start();
        //To make main method wait for other threads to finish
        t1.join();
        t2.join();
        //join will make sure that the main thread
        //waits for the child threads to complete
        System.out.println("Finalize Balance:"+acc.balance);
    }
}


/*
Code Explanation:
The synchronized keyword ensures that only one thread can execute
withdraw() operation ata atime,preventing race condition and ensuring correct balance deduction
ℹ️Points to remember
⭐Synchronization avoids race condition
⭐Locks critical section in application
⭐Slower but safe
⭐Essential for shared resources⭐ */
