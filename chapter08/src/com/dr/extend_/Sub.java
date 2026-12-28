package com.dr.extend_;


//输入ctrl + H 可以看到类的继承关系
public class Sub extends Base{//子类

    public Sub() {//构造器
        //super();//默认调用父类的构造器，写不写都会调用
        super("smith",18);
        //this指向本类，super指向父类
        System.out.println("Sub的无参构造器被调用");
    }
    public Sub(String name){
        super("tom0",30);
        //do nothing
        System.out.println("Sub的(String name,int age)构造器被调用");
    }
    public void sayOk(){//子类方法
        //非私有的属性和方法可以在子类直接访问
        //但是私有属性和方法不能在子类直接访问
        System.out.println("n1=" + n1 + " n2=" + n2 + " n3=" + n3 + " n4=" + getN4());//通过公共的方法访问私有的属性
        test100();
        test200();
        test300();
        //test400();
        // 私有的方法无法直接调用
        //通过父类提供公共的方法调用私有方法
        callTest400();
    }

}
