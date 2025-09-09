class numthread implements Runnable
{
    @Override
    public void run() {
        for(int i=1;i<=10;i++)
        {
            System.out.println(i);
            try {
                    Thread.sleep(100);
                } 
            catch (InterruptedException ex) 
               {
                    ex.printStackTrace();
                }
            
        }
    }
}

public class onetotenrun 
{
 public static void main(String[] args) {
    numthread t1 = new numthread();
    Thread th = new Thread(t1);
    th.start();
 }   
}
