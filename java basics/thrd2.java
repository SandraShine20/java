class myRunnable implements Runnable
{
    public void run()
    {
        System.out.println("thread is running using runnable interface");
    }
}

public class thrd2 {
    public static void main(String[] args) {
        myRunnable rn = new myRunnable();
        Thread t1 = new Thread(rn);//to use start method and initialze thread
        t1.start();
        System.out.println("main");
    }
}
