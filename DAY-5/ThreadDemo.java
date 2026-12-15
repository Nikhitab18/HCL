public class ThreadDemo {
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            System.out.println("Food order placed");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Restaurant confirms the order");
        });

        Thread t3 = new Thread(() -> {
            System.out.println("Food is served");
        });

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("All tasks completed");
    }
}