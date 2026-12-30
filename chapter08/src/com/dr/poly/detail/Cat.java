package com.dr.poly.detail;

public class Cat extends Animal{
    public void eat() {
        System.out.println("猫吃鱼");//方法重写
    }
    public void catchMouse() {
        System.out.println("猫抓老鼠");
    }
}
