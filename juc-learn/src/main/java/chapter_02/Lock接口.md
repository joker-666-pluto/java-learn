synchronized-同步锁
synchronized(this){}
多线程编程步骤：
1.创建资源类，在资源类创建属性和操作方法
2.创建多个线程调用资源类的操作方法
创建线程：继承Thread类、实现Runnable接口、使用Callable接口、使用线程池

Lock接口-java.util.concurrent.locks
ReentrantLock【可重入锁】
