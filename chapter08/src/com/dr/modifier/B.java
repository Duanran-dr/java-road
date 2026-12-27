package com.dr.modifier;

public class B {
    public void say(){
        A a = new A();
        //在同一个包下面，可以访问public protected 和默认修饰的属性或方法，不能访问privated修饰的属性或方法
        System.out.println("n1=" + a.n1 + ", n2=" + a.n2 + ", n3=" + a.n3 );
        //不能访问n4，不然会报错
    }

}
