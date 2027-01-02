package com.dr.homework.homework05;

public class Teacher extends Empolyee{
    private int classDay;
    private int classSal;//这两个用get，set方法来设置

    public Teacher(String name, double sal,int salMonth) {
        super(name, sal, salMonth);
    }

    @Override
    public void printSal() {
        //除了基本工资还有课酬
        System.out.println(getName() + "的全年工资为：" + (getSal() * getSalMonth() + classDay * classSal));
    }

    public int getClassDay() {
        return classDay;
    }

    public void setClassDay(int classDay) {
        this.classDay = classDay;
    }

    public int getClassSal() {
        return classSal;
    }

    public void setClassSal(int classSal) {
        this.classSal = classSal;
    }
}
