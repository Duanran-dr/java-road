package com.dr.poly.polyarr_;

public class Student extends Person{
    private double score;

    public Student(String name, int age, double score) {
        super(name, age);
        this.score = score;
    }
    public String say() {
        return "学生 " + super.say() + "\t" + " score=" + score;
    }
    public void study() {
        System.out.println("学生" + getName() + "正在学java...");
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }
}
