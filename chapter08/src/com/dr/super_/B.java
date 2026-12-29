package com.dr.super_;

public class B extends A{

    public int n1 = 888;
    //访问父类的属性，但不能访问父类的private属性 super.属性名
    public void hi(){
        System.out.println("n1=" + super.n1 + " n2=" + super.n2 + " n3=" + super.n3);
    }

    public void cal(){
        System.out.println("B的cal方法");
    }

    public void test(){
        System.out.println(super.n1);
    }
    //调用Base类的eat()方法
    public void eat(){
        super.eat();
    }

    public void sum(){
        System.out.println("B类的sum方法");
        //希望调用一个A类的cal方法
        //这时，因为子类B中没有cal方法，因此我们可以使用下面三种方式

        //找到cal方法，顺序是：
        //(1)先找本类，如果有，则调用
        //(2)如果没有，再找父类，如果有，并且可以调用，则调用
        //(3)如果父类没有，则继续找父类的父类，整个规则，就是一样的，直到 Object类
        //提示:如果查找方法的过程中，找到了，但是不能访问， 则报错
        //    如果查找方法的过程中，没有找到，则提示方法不存在
        //cal();
        //this.cal();//和cal()逻辑一样
        super.cal();//直接从父类开始寻找有没有cal()方法，可以在本类中创建一个cal()方法来看一下

        //演示调用调用父类的属性
        System.out.println(n1);//888
        System.out.println(this.n1);//888
        System.out.println(super.n1);//100


        //访问父类的方法，但是不能访问父类的private方法 super.方法名(参数列表)
        super.test100();
        super.test200();
        super.test300();
        //super.test400();//不能访问父类的private方法
    }
    //访问父类的构造器，super(参数列表) 必须放在构造器中的第一句，只能出现一句
    public B() {
        //super();//调用父类的构造器
        super("jack");
        System.out.println("B类的无参构造方法");
    }

}
