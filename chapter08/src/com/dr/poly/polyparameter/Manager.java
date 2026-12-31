package com.dr.poly.polyparameter;

public class Manager extends Employee{
    private double bonus;

    public Manager(String name, double salary, double bonus) {
        super(name, salary);
        this.bonus = bonus;
    }

    //重写getAnnual方法
    public double getAnnual(){
        return super.getAnnual() + bonus;
    }
    //添加一个管理方法
    public void manage(){
        System.out.println(getName() + "正在管理...");
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}
