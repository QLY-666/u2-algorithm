package sy10;

import java.util.LinkedList;

//利用链表当作栈
//addFirst(E e)：这是 LinkedList 提供的方法，意思是“把元素添加到链表的最前面（头部）”
//removeFirst()：这也是 LinkedList 提供的方法，意思是“移除并返回链表的最前面（头部）的元素”
//isEmpty()：这是 LinkedList 提供的方法，如果链表里没有任何元素，返回 true，否则返回 false

class MyStack {
    private LinkedList<Object> data = new LinkedList<>();

    public void push(Object t) {          // 压栈：头部进
        data.addFirst(t);
    }

    public Object pop() {                   // 弹栈：头部出（后进先出）
        return data.removeFirst();
    }

    public boolean isEmpty() {
        return data.isEmpty();
    }
}

public class test3 {
    public static void main(String[] args) {
        MyStack stack = new MyStack();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        while (!stack.isEmpty()) {
            System.out.println("弹出：" + stack.pop());
        }
        // 输出顺序 C、B、A —— 最后压入的 C 最先弹出
    }
}
