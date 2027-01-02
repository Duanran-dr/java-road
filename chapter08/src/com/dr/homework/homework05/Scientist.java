package com.dr.homework.homework05;

public class Scientist extends Empolyee{//子类
    private double bonus;//也是用set，get方法来设置

    public Scientist(String name, double sal,int salMonth) {
        super(name, sal, salMonth);
    }

    //重写打印全年工资的方法
    @Override
    public void printSal() {
        System.out.println(getName() + "的全年工资为：" + (getSal() * getSalMonth()  + bonus));//注意奖金位置添加括号，不然奖金会被当成字符串输出
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}
