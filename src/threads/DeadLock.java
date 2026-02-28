package threads;

import java.awt.color.ICC_ColorSpace;

public class DeadLock {
    static final Object accountA=new Object();
    static final Object accountB=new Object();

    static void main(String[] args) {
        Thread t1=new Thread(()->{
            synchronized(accountA){
                System.out.println("Thread 1 locked Account A");
                try{
                    Thread.sleep(2000);     //for delay
                }catch(Exception e){}
                synchronized(accountB){
                    System.out.println("Thread 1 locked Account B");
                }
            }
        });
        Thread t2=new Thread(()->{
            synchronized(accountB){
                System.out.println("Thread 2 locked Account B");
                try{
                    Thread.sleep(2000);     //for delay
                }catch(Exception e){}
                synchronized(accountA){
                    System.out.println("Thread 2 locked Account A");
                }
            }
        });
        t1.start();
        t2.start();

    }
}

/*
Thread-1 acquires a lock on Account A and then sleeps,giving
Thread-2 to acquire a lack on Account B.Now,Thread-1 waits for
Account A & Thread-2 waits for Account B.Since neither thread
releases the lock.Both keep waiting & thus creating a deadlock ❌🔏
ℹ️DEADLOCK Explanation:Deadlock occurs when each thread is holding
a resource & waiting for the other to release it
 */