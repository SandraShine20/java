class numthread extends Thread
{
    int s,e;

    public numthread(int st,int en) {
        this.s=st;
        this.e=en;
    }
    
    public void run()
    {
        for(int i=s;i<=e;i++)
        {
            System.out.println(Thread.currentThread().getName()  +" :"+ i);
        }
    }
}


public class onetoten {
    public static void main(String[] args) {
        numthread t1=new numthread(1,5);
        numthread t2=new numthread(6,10);

        t1.setName("1st thread");
        t2.setName("2nd thread");
        
        t1.start();
        t2.start();//concurrent execution

    }
    
}
