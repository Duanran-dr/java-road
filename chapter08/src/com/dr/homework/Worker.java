package com.dr.homework;

public class Worker extends Empolyee{
    public Worker(String name, double daysal, int workdays, double grade) {
        super(name, daysal, workdays, grade);
    }
    @Override
    public void printsal(){
        super.printsal();//直接调用父类的打印工资方法，因为员工没有奖金
    }
}
