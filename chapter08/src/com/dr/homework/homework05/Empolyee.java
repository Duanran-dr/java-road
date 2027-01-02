package com.dr.homework.homework05;

public class Empolyee {//父类
    private String name;
    private double sal;
    private int salMonth;//13薪 15薪水 12薪

    public Empolyee(String name, double sal, int salMonth) {
        this.name = name;
        this.sal = sal;
        this.salMonth = salMonth;
    }
    //打印员工全年工资
    public void printSal() {
        System.out.println(name + " 的全年工资为：" + sal * salMonth);
    }
    public int getSalMonth() {
        return salMonth;
    }

    public void setSalMonth(int salMonth) {
        this.salMonth = salMonth;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSal() {
        return sal;
    }

    public void setSal(double sal) {
        this.sal = sal;
    }
}
