package com.dr.super_;

public class A extends Base{
    public int n1 = 100;
    protected int n2 = 200;
    int n3 = 300;
    private int n4 = 400;

    public A() {
        System.out.println("A类的无参构造方法");
    }//A的无参构造器
    public A(String name){
        System.out.println("A的有参构造方法");
    }//A的有参构造器
    //A中创建一个cal方法
    public void cal(){
        System.out.println("A的cal方法");
    }

    public void test100(){
        System.out.println("A类的test100方法");
    }
    protected void test200(){
        System.out.println("A类的test200方法");
    }

    void test300(){
        System.out.println("A类的test300方法");
    }
    private void test400(){
        System.out.println("A类的test400方法");
    }

    public void setN1(int n1) {
        this.n1 = n1;
    }

    public int getN1() {
        return n1;
    }

    public int getN2() {
        return n2;
    }

    public void setN2(int n2) {
        this.n2 = n2;
    }

    public int getN3() {
        return n3;
    }

    public void setN3(int n3) {
        this.n3 = n3;
    }

    public int getN4() {
        return n4;
    }

    public void setN4(int n4) {
        this.n4 = n4;
    }
}
