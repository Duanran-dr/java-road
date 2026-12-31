package com.dr.poly.polyparameter;

public class Worker extends Employee{
    public Worker(String name, double salary) {
        super(name, salary);
    }

    //重写getAnnual方法
    public double getAnnual() {
        return super.getAnnual();
    }//普通员工的年薪无奖金，所以直接调用父类的年薪方法即可
    //添加一个work方法
    public void work(){
        System.out.println(getName() + "正在工作...");
    }
}
