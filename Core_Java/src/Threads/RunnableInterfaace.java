package Threads;

// Runable is a functional interface

public class RunnableInterfaace {
    public static void main() {
//        Runnable obj1 = new A();
//        Runnable obj2 = new B();
//        Thread t1 = new Thread(obj1);
//        Thread t2 = new Thread(obj2);
//        t1.start();
//        t2.start();

        // As runnable is a functional interface , hence
        Runnable obj1 = () ->
        {
            for(int i = 1 ; i <= 5 ; i++){
                System.out.println("Hi");
                try {Thread.sleep(10);} catch (Exception e) {e.printStackTrace();}
            }
        };
        obj1.run();





    }
}
