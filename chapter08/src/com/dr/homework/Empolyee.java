package com.dr.homework;

public class Empolyee {
    private String name;
    private double daysal;
    private int workdays;
    //员工隐藏属性，工资等级，1.0-1.2
    private double grade;

    public Empolyee(String name, double daysal, int workdays, double grade) {
        this.name = name;
        this.daysal = daysal;
        this.workdays = workdays;
        this.grade = grade;
    }

    //员工方法，打印工资
    public void printsal(){
        System.out.println("员工姓名：" + name + ", 工资为：" + daysal * workdays * grade);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getDaysal() {
        return daysal;
    }

    public void setDaysal(double daysal) {
        this.daysal = daysal;
    }

    public int getWorkdays() {
        return workdays;
    }

    public void setWorkdays(int workdays) {
        this.workdays = workdays;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }
}
