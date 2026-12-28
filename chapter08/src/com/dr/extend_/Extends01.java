package com.dr.extend_;

/**
 * 继承的测试类,继承的引入，如果一个类中有很多属性和方法，而另一个类中也有很多相同的属性和方法，那么可以考虑使用继承
 * 那么如果直接写的话会让代码的复用性变得很差，从而引出继承的概念
 */

public class Extends01 {
    public static void main(String[] args) {
        //小学生考试
        Pupil pupil = new com.dr.extend_.Pupil();
        pupil.name = "小明";
        pupil.age = 12;
        pupil.setScore(90);
        pupil.testing();
        pupil.pupilinfo();

        //大学生考试
        Graduate graduate = new com.dr.extend_.Graduate();
        graduate.name = "大明";
        graduate.age = 22;
        graduate.setScore(95);
        graduate.testing();
        graduate.graduateinfo();
    }
}
