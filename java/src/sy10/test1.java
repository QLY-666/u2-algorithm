package sy10;
import java.util.ArrayList;

//1.setDirection和setSpeed：本质是setter方法，即一种规范，和上面的this.direction = direction;不同，构造方法里的
//相当于初始化，而setDirection里的是对象运行中随时修改方向，即后续修改direction就是通过这个方法去修改

//2.toString：Java 中所有类的“老祖宗”——Object 类里自带的一个方法。
//它的核心任务是把一个 Java 对象转换成一段人类能看懂的字符串
//为什么要重写（Override）它？默认的 toString() 毫无用处，所以重写以便返回时能看到代码状态

//3.toString在特定场景下它会被自动（默认）调用：最常见的自动调用场景就是打印和字符串拼接：
//打印对象：当你写 System.out.println(tank2对象); 时，
//Java 发现你要打印的是一个对象，它就会在底层偷偷帮你执行 tank2对象.toString()。
//字符串拼接：当你写 String info = "坦克信息：" + tank2对象; 时，
//Java 也会自动调用它的 toString() 方法把对象转成字符串，然后再拼接到一起

class Tank {
    private int x;
    private int y;
    private String direction;
    private int speed;
    private boolean alive;
    private String color;

    public Tank(int x, int y, String direction, int speed,
                boolean alive, String color) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.speed = speed;
        this.alive = alive;
        this.color = color;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    @Override
    public String toString() {
        return "Tank[(" + x + "," + y + ") 方向=" + direction
                + " 速度=" + speed + " 存活=" + alive
                + " 颜色=" + color + "]";
    }
}

public class test1 {
    public static void main(String[] args) {
        ArrayList<Tank> list = new ArrayList<>();
        list.add(new Tank(10, 20, "U", 5, true, "绿色"));
        list.add(new Tank(60, 30, "D", 3, true, "灰色"));
        list.add(new Tank(90, 50, "L", 3, true, "黄色"));

        for (Tank t : list) {
            System.out.println(t);
        }
        list.get(0).setDirection("R");
        list.get(0).setSpeed(8);
        System.out.println("修改后：" + list.get(0));
    }
}
