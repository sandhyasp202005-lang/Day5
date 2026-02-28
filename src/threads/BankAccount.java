package threads;
//RaceCondition
public class BankAccount {
    int balance=1000;
    //Make sures any one thread can access withdraw i.e,one after the other
   void withdraw(int amount){
        balance -= amount;
    }
    public static void main(String[] args)throws InterruptedException{
        BankAccount acc=new BankAccount();
        Thread t1=new Thread(()->acc.withdraw(500));
        Thread t2=new Thread(()->acc.withdraw(500));
        t1.start();
        t2.start();
        //To make main method wait for other threads to finish
        //t1.join();
        //t2.join();
        //join will make sure that the main thread
        //waits for the child threads to complete
        System.out.println("Finalize Balance:"+acc.balance);
    }
}

/*
Both the threads t1 and t2 access and modify the same balance variable
simultaneously.Due to lack of synchronization, the final balance becomes consistent
ℹ️Points to remember:
⭐Shared data causes issues
⭐Executes order is unpredictable
⭐Leads to data inconsistency
⭐Need Synchronization to solve race Condition
 */