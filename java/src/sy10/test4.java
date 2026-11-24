package sy10;

import java.util.ArrayList;

//泛型<>：<>内填一种类型，后面的变量默认就是这种类型，允许我们在定义类、接口或方法时，
// 不预先指定具体的数据类型，而是用一个“占位符”（通常写在尖括号 <> 内）来代替，
// 等到真正创建对象或调用方法时，再告诉编译器这个占位符到底代表什么类型。

//1. 具体的类或接口（最常见）
//当你明确知道这个容器只能装什么类型的数据时，直接写对应的类名或接口名：
//写自定义类：ArrayList<Tank2> list = new ArrayList<>();（只能装 Tank2 对象）
//写包装类：ArrayList<Integer> list = new ArrayList<>();（注意：不能写 <int>，必须写对应的包装类 Integer）
//写接口：ArrayList<Runnable> list = new ArrayList<>();

//2. 泛型占位符（字母）
//在定义泛型类、接口或方法时，由于此时还不知道具体要装什么类型，就用单个大写字母作为占位符。业界有通用的命名规范：
//<T>（Type）：表示任意引用类型，最常用。
//<E>（Element）：表示集合中的元素，如 List<E>、Set<E>。
//<K, V>（Key, Value）：表示键值对，如 Map<K, V>。
//<N>（Number）：表示数字类型。
//<S, U, V>：当需要多个泛型参数时，按顺序使用。

//3. 通配符 <?>
//当你需要一个“能接收任意泛型类型”的引用时，可以使用问号 ? 作为无界通配符。
// 例如 List<?> list = new ArrayList<>(); 表示这个 list 可以指向装有任何类型元素的 ArrayList，
// 但通常只能读取，不能往里添加元素（除了 null）。

//4.ArrayList<ArrayList<String>> grade = new ArrayList<>()的todo <>()：语法糖，相当于new ArrayList<ArrayList<String>>

//todo 5.<object>:相当于可以存任何数据，所以用add时不需要强转类型,但是取出来的数据默认是object，其它类型一样要强制转换

//eg.
//不写泛型（原始类型）
//LinkedList rawData = new LinkedList();
//rawData.add("坦克");
// 取数据时必须手动强转 (String)
//String s = (String) rawData.get(0);

//写了泛型
//LinkedList<Object> safeData = new LinkedList<>();
//safeData.add("坦克");
//String s = safeData.get(0);

//取数据时不需要强转，编译器知道它是什么类型

//注意：LinkedList<Object> safeData = new LinkedList<>();
//safeData.add("坦克");
//因为 safeData 声明的是装 Object，所以 get 出来的是 Object
//todo 想当 String 用，还是得强转
//String s = (String) safeData.get(0);

//todo 6.双重集合即“集合套集合”：外层 ArrayList 的每个元素又是一个 ArrayList<String>（一个班级的学生名单）。两层循环遍历即可。
//todo 相当于grade内存ArrayList<String>类型的数据，而ArrayList<String>就是班级

public class test4 {
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> grade = new ArrayList<>();
        ArrayList<String> class1 = new ArrayList<>();
        ArrayList<String> class2 = new ArrayList<>();
        class1.add("张三");
        class1.add("李四");
        class2.add("王五");
        class2.add("赵六");

        grade.add(class1);
        grade.add(class2);

        //1. 外层循环：遍历“班级”：for (int i = 0; i < grade.size(); i++) {
        //这是一个传统的 for 循环。
        //grade.size() 获取的是总共有多少个班级。
        //i 就是班级的索引（从 0 开始）。如果有 3 个班，i 就会依次变成 0、1、2。

        for (int i = 0; i < grade.size(); i++) {
            System.out.println((i + 1) + "班：");

            //内层循环：遍历“学生名字”： for (String name : grade.get(i)) {
            //        System.out.println(name);
            //    }
            //}

            //grade.get(i)：这是最关键的一步。它从外层集合中取出第 i 个班级。
            //因为每个班级本身就是一个装着名字的集合，所以这里取出来的是一个集合。

            //for (String name : ...)：这叫做 增强 for 循环（foreach）。
            // 它的意思是：把刚刚取出来的那个班级集合里的每一个元素（也就是学生的名字 name），挨个拿出来。

            //System.out.println(name);：把拿到的名字打印出来。
            for (String name : grade.get(i)) {
                System.out.println(name);
            }
            System.out.println("====");
        }
    }
}
