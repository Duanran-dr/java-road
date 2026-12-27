package com.dr.modifier;

public class Test {
    public static void main(String[] args) {
        A a = new A();
        a.m1();//调用A中的方法
        B b = new B();
        b.say();//B方法中调用了A方法
        //不同类中，可以访问public protected 默认修饰的属性或方法，不能访问private修饰的属性或方法
        a.m1();
        a.m2();
        a.m3();
    }
}
