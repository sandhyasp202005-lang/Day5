package threads;

public class FestRegistration {
    static class FormFilling extends Thread{
        public void run(){
            System.out.println("Form Filling Started");
        }
    }
    static class DocumentUpload extends Thread{
        public void run(){
            System.out.println("Document Upload Started");
        }
    }
    static class EmailNotification extends Thread{
        public void run(){
            System.out.println("Confirmation Email Sent");
        }
    }

    static void main(String[] args) {
        FormFilling t1=new FormFilling();
        DocumentUpload t2=new DocumentUpload();
        EmailNotification t3=new EmailNotification();
        t1.start();
        t2.start();
        t3.start();
    }
}

/*
Points to remember
⭐Java Programs starts with one main thread
⭐Threads allow parallel execution -> concurrency
⭐Output order is not guaranteed
⭐Threads share the same memory
⭐Improves the performance & responsiveness
⭐When start() is called,the JVM creates a new thread
⭐When run() is called directly,there is no concurrency
ℹ️Process vs Thread
⭐Process is a running program
⭐Thread:A path of execution inside the program
⭐A Process has its own memory
⭐Threads share the same memory
⭐Creating a Thread is cheaper than creating a Process
⭐Examples:Process->Chrome Browser Thread->New Tab Of Chrome
🟢Closing a tab will not close Chrome or kill chrome
 */