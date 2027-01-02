package com.dr.homework;

public class Manager extends Empolyee {
    private double bonus;

    public Manager(String name, double daysal, int workdays, double grade) {
        super(name, daysal, workdays, grade);
    }

    //重写打印工资方法
    public void printsal(){
        System.out.println("经理姓名：" + getName() + ", 工资为：" + (getDaysal() * getWorkdays() * getGrade() + bonus));
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}
