package com.dr.extend_;

public class Base extends TopBase{//父类
    //属性初始化
    public int n1 = 100;
    protected int n2 = 200;
    int n3 = 300;
    private int n4 = 400;
    //无参构造器
//    public Base() {
//        System.out.println("Base的无参构造器被调用");
//    }
    public Base(String name,int age) {
        super();//默认调用到TopBase的无参构造器
        System.out.println("Base的(String name,int age)构造器被调用");
    }
    //用不同修饰符修饰不同的方法
    public void test100(){
        System.out.println("test100");
    }
    protected void test200(){
        System.out.println("test200");
    }
    void test300(){
        System.out.println("test300");
    }
    private void test400(){
        System.out.println("test400");
    }
    public int getN4(){//父类定义一个公共的方法来访问n4
        return n4;
    }
    public void callTest400(){
        test400();
    }
}
