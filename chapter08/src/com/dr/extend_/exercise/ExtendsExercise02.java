package com.dr.extend_.exercise;

public class ExtendsExercise02 {
    public static void main(String[] args) {
        C c = new C();
    }
}

class A {//A类

    public A() {
        System.out.println("我是A类");
    }
}

class B extends A {//B类,继承A类

    public B() {
        System.out.println("我是B类的无参构造");
    }

    public B(String name) {
        //这里还有一个默认的super();
        System.out.println(name + "我是B类的有参构造");
    }
}
class C extends B {//C类，继承 B类
    public C() {
        this("hahah");
        System.out.println("我是c类的无参构造");
    }
    public C(String name) {
        System.out.println(name + "我是C类的有参构造");
    }
}
