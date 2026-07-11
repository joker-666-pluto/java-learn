package chapter_01;

public class Main {
    public static void main(String[] args) {
        Thread aa=new Thread(()->{
            System.out.println(Thread.currentThread().getName()+"::"+Thread.currentThread().isDaemon());
            while (true){}
        },"aa");
        // 设置守护线程
        aa.setDaemon(true);// 没有用户线程了，都是守护线程，jvm就会结束
        aa.start();

        System.out.println(Thread.currentThread().getName()+" is over");
    }
}
