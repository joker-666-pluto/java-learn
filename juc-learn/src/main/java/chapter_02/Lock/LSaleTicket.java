package chapter_02.Lock;

import java.util.concurrent.locks.ReentrantLock;

class LTicket{
    private int number=30;
    //创建可重入锁
    private final ReentrantLock lock=new ReentrantLock();

    public void sale(){
        //上锁
        lock.lock();
        try{
            //判断是否有票
            if (number>0){
                System.out.println(Thread.currentThread().getName()+"卖出："+(number--)+"剩下"+number);
            }
        }finally {
            lock.unlock();
        }
    }
}

public class LSaleTicket {
    public static void main(String[] args) {
        LTicket ticket = new LTicket();
        //创建线程
        new Thread(()->{
            for (int i=0;i<40;i++){
                ticket.sale();
            }
        },"AA").start();
        new Thread(()->{
            for (int i=0;i<40;i++){
                ticket.sale();
            }
        },"BB").start();
        new Thread(()->{
            for (int i=0;i<40;i++){
                ticket.sale();
            }
        },"CC").start();

    }
}
