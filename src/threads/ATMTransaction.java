package threads;

public class ATMTransaction extends Thread{
    public void run(){
        System.out.println("Processing ATM Transaction");
    }

    static void main(String[] args) {
        ATMTransaction t=new ATMTransaction();
        System.out.println("Thread State "+t.getState());
        t.start();
        System.out.println("Thread safe after start: "+t.getState());
    }
}
/*
ℹ️COde Explanation :
Initially the thread is in the NEW state.After calling start(),
it moves to RUNNABLE and executes the run() method
The exact timing of the state changes depends on the JVM scheduler
ℹ️Points to remember:
⭐Thread is created once
⭐start() changes state
⭐thread cannot be started
⭐Final state is TERMINATED or DEAD
⭐⭐⭐⭐⭐⭐

 */