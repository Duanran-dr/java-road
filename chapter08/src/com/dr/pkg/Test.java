package com.dr.pkg;

import com.dr.modifier.A;

public class Test {
    public static void main(String[] args) {

        A a = new A();
        //在不同的包下，可以访问public修饰的属性和方法
        //但是不能访问 protected 默认，private修饰的属性和方法
        System.out.println("a.n1= " + a.n1);
        a.m1();//不同包下，只可以访问public修饰的方法
    }
}
