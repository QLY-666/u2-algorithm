package sy11;

//1.Thread:用于创建多线程，即可以让方法同时运行
//2.todo public class ticketthread1 extends Thread：让ticketthread1继承thread类的所有方法，并且这里的ticketthread1是主类
//3.todo @Override public void run() :重写run():是因为run就是要执行的线程要做的事，原来是空白的，因此要重写
//4.todo run包含在了start(),因为start就是开始执行run方法
//5.sleep(i):使线程休眠i毫秒，代码里用于模拟延迟
//6.getname()；就是获取线程的名字，下面t1.setName("窗口1");就是给线程命名
//7.代码没用到同步机制，导致因多线程并发导致数据竞争而产生超卖和负数票

public class ticketthread1 extends Thread {
    private static int ticket = 200;

    @Override
    public void run() {
        while(true) {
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

    public static void main(String[] args) {
        ticketthread1 t1 = new ticketthread1();
        t1.setName("窗口1");
        t1.start();

        ticketthread1 t2 = new ticketthread1();
        t2.setName("窗口2");
        t2.start();

        ticketthread1 t3 = new ticketthread1();
        t3.setName("窗口3");
        t3.start();

        ticketthread1 t4 = new ticketthread1();
        t4.setName("窗口4");
        t4.start();
    }

}

