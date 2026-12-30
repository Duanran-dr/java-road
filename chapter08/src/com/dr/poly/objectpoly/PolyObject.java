package com.dr.poly.objectpoly;

public class PolyObject {
    public static void main(String[] args) {
        //体验对象的多态特点

        //animal 编译类型就是Animal，运行类型是Dog
        Animal animal = new Dog();
        //因为运行时，执行到改行时，animal的运行类型时Dog，所以cry是Dog的cry
        animal.cry();//小狗汪汪叫

        //animal编译类型是Animal，运行类型变成了Cat，所以cry是Cat的cry
        animal = new Cat();
        animal.cry();//小猫喵喵叫


    }

}
