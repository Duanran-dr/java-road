package com.dr.poly.detail;

public class PolyDetail {
    public static void main(String[] args) {

        //向上转型：父类引用指向了子类对象
        //语法：父类类型引用名 = new 子类类型();
        //
        Animal animal = new Cat();
        Object object = new Cat();//也可以，因为object也是cat的父类

        //向上转型调用方法的规则如下：
        //(1)可以调用父类中的所有成员(需遵守访问权限)
        //(2)但是不能调用子类的特有的成员
        //(3)因为在编译阶段，能调用哪些成员，是由编译类型来决定的
        //animal.catchMouse();错误
        //(4)最终运行效果看子类(运行类型)的具体实现，即调用方法时，按照从子类(运行类型)开始查找方法
        //然后调用，规则我前面我们讲的方法调用规则一致。
        animal.eat();//猫吃鱼，这里是因为方法重写的原因所以可以调用子类中的eat()方法
        animal.run();//跑
        animal.show();//hello，你好
        animal.sleep();//睡

        //向下转型:
        //老师希望，可以调用Cat的 catchMouse方法
        //多态的向下转型
        //(1)语法:子类类型 引用名=(子类类型)父类引用;
        //问一个问题?cat 的编译类型 Cat，运行类型是 Cat
        Cat cat = (Cat) animal;
        cat.catchMouse();//向下转型之后可以调用子类特有的方法
        cat.eat();//向下转型之后还是可以调用父类的方法
        cat.run();
        //(2)要求父类的引用必须指向的是当前目标类型的对象

        //Dog dog = (Dog) animal;//是不行的，相当于想要强制将一只猫转化为一只狗,因为当前animal指向的对象是cat
        System.out.println("ok~~");

    }
}
