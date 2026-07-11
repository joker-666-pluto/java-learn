package chapter_03.sync;

//1.创建资源类

class Share {
    private int number=0;

    //+1
    public synchronized void incr() throws InterruptedException {
        // 判断 干活 通知
        while (number!=0){
            this.wait(); //在哪里睡就会在哪里醒，之前的判断可能不会生效了，所以会有虚假唤醒,所以wait()要写在循环里面
        }

        number++;
        System.out.println(Thread.currentThread().getName()+"::"+number);
        this.notifyAll();
    }

    //-1
    public synchronized void decr() throws InterruptedException {
        // 判断
        while(number!=1){
            this.wait();
        }
        // 干活
        number--;
        System.out.println(Thread.currentThread().getName()+"::"+number);
        //通知
        this.notifyAll();
    }

}

public class ThreadDemo1 {
    public static void main(String[] args) throws InterruptedException {
        Share share = new Share();
        new Thread(()->{
            for(int i=0;i<10;i++){
                try {
                    share.incr();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        },"aa").start();
        new Thread(()->{
            for(int i=0;i<10;i++){
                try {
                    share.decr();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        },"bb").start();
        new Thread(()->{
            for(int i=0;i<10;i++){
                try {
                    share.incr();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        },"cc").start();
        new Thread(()->{
            for(int i=0;i<10;i++){
                try {
                    share.decr();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        },"dd").start();

    }
}
