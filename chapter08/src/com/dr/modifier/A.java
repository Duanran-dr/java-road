package com.dr.modifier;

public class A {
/*
使用的注意事项
1.修饰符可以用来修饰类中的属性，成员方法以及类
2.只有 默认的 和 public 才能修饰类!，并且遵循上述访问权限的特点。
3.因为没有学习继承，因此关于在子类中的访问权限，我们讲完子类后，在回头讲解
4.成员方法的访问规则和属性完全一样.
 */
    //四个属性，分别使用不同的访问修饰符来修饰
    public int n1 = 100;
    protected int n2 = 100;
    int n3 = 300;
    private int n4 = 400;
    public void m1() {
        //该方法可以访问四个属性，在同一个类中，可以访问public protected 默认 private四种修饰符修饰的属性和方法
        System.out.println("n1=" + n1 + ", n2=" + n2 + ", n3=" + n3 + ", n4=" + n4);
    }
    protected void m2(){}
    void m3(){}
    private void m4(){
        m1();
        m2();
        m3();
        //m4();//同一个类中四种修饰符所修饰的方法都可以使用
    }
}
