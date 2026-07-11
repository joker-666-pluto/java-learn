package chapter_02;

//创建资源类
class Ticket{
    private  int number=30;
    public synchronized void sale(){
        //判断是否有票
        if (number>0){
            System.out.println(Thread.currentThread().getName()+"卖出："+(number--)+"剩下"+number);
        }
    }

}

public class SaleTickte {
    public static void main(String[] args) {
        Ticket ticket = new Ticket();
        //创建三个线程
        new  Thread(new Runnable(){
            @Override
            public void run() {
                //卖票
                for (int i = 0; i < 100; i++) {
                    ticket.sale();
                }
            }
        },"AA").start();
        new  Thread(new Runnable(){
            @Override
            public void run() {
                for (int i = 0; i < 100; i++) {
                    ticket.sale();
                }
            }
        },"BB").start();
        new  Thread(new Runnable(){
            @Override
            public void run() {
                //卖票
                for (int i = 0; i < 100; i++) {
                    ticket.sale();
                }
            }
        },"CC").start();
    }
}
