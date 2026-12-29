package com.dr.override;

public class Student extends Person{
    public int id;
    private double score;

    public Student(String name,int age,int id,double score) {
        super(name,age);
        this.id = id;
        this.score = score;
    }

    public String say() {
        return super.say() + " Student id=" + this.id + " score=" + this.score;
    }

}
