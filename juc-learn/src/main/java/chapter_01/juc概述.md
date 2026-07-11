1.概念：
juc-java.util.concurrent
进程-程序的一次运行活动，系统进行资源分配和调度的基本单位
线程-os能够进行运算调度的最小单位
线程状态-Thread.State：NEW,RUNNABLE,BLOCKED,WAITING【不见不散】,TIMED_WAITING【过时不候】,TERMINATED
wait:Object的方法
sleep:Thread的静态方法
sleep不会释放锁也不占用锁，wait会释放锁，前提是当前线程占有锁【即代码在synchronized中】
都会被interrupted中断
并发：同一时刻多个线程访问一个资源【电商秒杀】
并行：多项工作一起工作，最后汇总
管程【monitor，锁】：同步机制、同一时间只有一个线程能访问被保护的数据【临界区加锁】
jvm同步基于进入和退出，使用管程对象实现的
用户线程：自定义线程
守护线程：如垃圾回收

