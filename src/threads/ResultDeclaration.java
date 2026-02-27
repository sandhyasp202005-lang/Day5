package threads;

public class ResultDeclaration {
    synchronized void declareResult() throws Exception{
       System.out.println("Waiting for arrival");
       wait();
        System.out.println("Result Declared");
    }
synchronized void approve(){
        notify();
}
    static void main(String[] args) throws Exception{
        ResultDeclaration rd=new ResultDeclaration();
        new Thread(() -> {
                    try {
                        rd.declareResult();
                    } catch (Exception e) {}
                    }).start();
        Thread.sleep(2000);
        new Thread(() ->
            rd.approve()).start();
    }
}

/*
The declareResult() method waits until another thread calls
notify().During the thread releases the lock,allowing other threads to enter the synchronized code.

 ℹ️Points to remember:
 ⭐sleep()->time based
 ⭐wait()->condition based
 ⭐wait()->releases lock-> by the notify method
 ⭐wait() is used inter-threaded communication
 ✅Order-Placed->Preparing->Prepared->Delivering-Delivered
 */