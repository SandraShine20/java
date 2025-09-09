class Mythread extends Thread
{
    @Override
    public void run() {
        System.out.println("current thread name: " + Thread.currentThread().getName());
        System.out.println("run method called");
    }
}
// class Secthread extends Thread
// {
//     @Override
//     public void run() {
//         // TODO Auto-generated method stub
//         System.out.println("second thread using THREAD class");
//     }
// }
// class thirdthread extends Thread
// {
//     public void run()
//     {
//         System.out.println("third thread");
//     }
// }
public class thrd1 
{
 public static void main(String[] args) {
    Mythread t1 = new Mythread();
    // t1.start();
    t1.start();
    t1.run();
    t1.run();
 }   
}