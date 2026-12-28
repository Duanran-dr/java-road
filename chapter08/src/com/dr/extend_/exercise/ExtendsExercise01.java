//package com.dr.extend_.exercise;
//
//public class ExtendsExercise01 {
//    public static void main(String[] args) {
//        B b = new B();//输出什么？
//        //关键在于分析出有默认的super()调用
//    }
//}
//
//class A{
//    public A() {
//        System.out.println("a");
//    }
//    public A(String name) {
//        System.out.println("a name");
//    }
//}
//
//class B extends A{
//    public B() {
//        this("abc");//创建B对象时，因为已经有this了，所以这里不会默认调用super();
//        System.out.println("b");
//    }
//    public B(String name){
//        //super();//关键在于这里默认有一个super()调用
//        System.out.println("b name");
//    }
//}