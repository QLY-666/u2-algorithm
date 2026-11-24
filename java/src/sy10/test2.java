package sy10;

import java.util.LinkedList;
import java.util.Objects;

//1.equals()：来源于 Java 中所有类的“老祖宗”——Object 类24。
//默认行为：在 Object 类中，equals() 的默认实现其实和 == 运算符一模一样，也就是比较两个对象的内存地址，判断它们是不是同一个对象
//重写后用于比较内容相同而非内存地址相同
//注：要顺带重写@Override
//    public int hashCode() {
//        return Objects.hash(x, y);
//    }
//}

//2.LinkedList：链表，

class Tank2 {
    private int x;
    private int y;
    private String direction;
    private int speed;
    private boolean alive;
    private String color;

    public Tank2(int x, int y, String direction, int speed, boolean alive, String color) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.speed = speed;
        this.alive = alive;
        this.color = color;
    }

    @Override
    public String toString() {
        return "Tank2[(" + x + "," + y + ") 方向=" + direction + " 速度=" + speed + " 存活=" + alive + " 颜色=" + color + "]";
    }

    //1. @Override
    //这是一个注解，告诉编译器：“我正在重写父类（Object 类）的 equals 方法”。
    //它的作用是让编译器帮你检查，如果你不小心把方法名拼错了（比如写成 equal），编译器会直接报错，帮你避免低级失误。

    //2. if (this == obj) return true;
    //这是“自反性”检查，也是一个性能优化。
    //this 代表当前对象，obj 是传进来要比较的对象。
    //如果它们俩在内存中的地址完全一样（即 this == obj），说明它们根本就是同一个东西，那肯定相等，直接返回 true，不用再往下比了。

    //3. if (!(obj instanceof Tank)) return false;
    //这是“类型安全检查”，非常关键。
    //instanceof 是 Java 的关键字，用来判断左边的对象是不是右边类的实例。
    //因为 equals 方法的参数是 Object 类型（所有类的父类），传进来的可能是任何类型（比如一个 String 或者 Car）。
    //这行代码的意思是：如果传进来的对象不是 Tank 类型（或者传进来的是 null），那肯定不相等，直接返回 false。这能有效防止后面的代码在强制转换时报错（ClassCastException）。

    //4. Tank other = (Tank) obj;
    //这是“强制类型转换”。
    //经过上一行的检查，我们已经确定 obj 肯定是一个 Tank 对象了。
    //但是编译器只知道它是 Object 类型，不能直接调用 Tank 特有的属性（比如 x 和 y）。
    //所以这里用 (Tank) 把它强制转换成 Tank 类型，并赋值给一个临时变量 other，方便后面访问它的属性。

    //5. return this.x == other.x && this.y == other.y;
    //这是“核心业务逻辑”。
    //这行代码才是真正的比较规则：只要当前坦克的 x 坐标等于另一辆坦克的 x 坐标，并且当前坦克的 y 坐标等于另一辆坦克的 y 坐标，就认为这两辆坦克是“相等”的（即重复的），返回 true；否则返回 false。

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tank2 tank = (Tank2) o;
        return x == tank.x && y == tank.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}

public class test2 {
    public static void main(String[] args) {
        LinkedList<Tank2> list = new LinkedList<>();
        list.add(new Tank2(10, 20, "U", 5, true, "绿色"));
        list.add(new Tank2(60, 30, "D", 3, true, "灰色"));
        list.add(new Tank2(10, 20, "L", 4, true, "黄色"));
        list.add(new Tank2(60, 30, "R", 3, true, "蓝色"));

        LinkedList<Tank2> result = new LinkedList<>();

        for (Tank2 t : list) {
            if (!result.contains(t)) {
                result.add(t);
            }
        }

        System.out.println("去重后的坦克:");
        for (Tank2 t : result) {
            System.out.println(t);
        }
    }
}