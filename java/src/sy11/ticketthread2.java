package sy11;

//todo synchronized是Java中用于实现多线程同步的内置锁机制，
//todo 其核心作用是保证同一时刻只有一个线程能执行被它修饰的代码，从而解决多线程并发访问共享资源时的数据不一致问题
//todo 4 个窗口（线程）同时卖同一批票（共享变量 tickets）。
// 如果没有 synchronized，当票数剩 1 张时，多个线程可能同时判断出“还有票”，导致同一张票被卖出多次（即超卖现象）

public class ticketthread2 extends Thread {
    private static int ticket = 200;

    @Override
    public void run() {
        while(true) {

            synchronized (ticketthread2.class) {
                if(ticket <= 0) {
                    System.out.println(getName()+"的票已售完！");
                    break;
                }

                try {
                    Thread.sleep(5);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println(getName()+"已卖出了第"+ticket+"张票！");
                ticket--;
            }

        }
    }

    public static void main(String[] args) {
        ticketthread2 t1 = new ticketthread2();
        t1.setName("窗口1");
        t1.start();

        ticketthread2 t2 = new ticketthread2();
        t2.setName("窗口2");
        t2.start();

        ticketthread2 t3 = new ticketthread2();
        t3.setName("窗口3");
        t3.start();

        ticketthread2 t4 = new ticketthread2();
        t4.setName("窗口4");
        t4.start();
    }

}

