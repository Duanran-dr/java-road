package com.dr.extend_.improve_;

/*
   通过继承来修改提高代码的复用性
 */
public class Extends01 {
    public static void main(String[] args) {
        com.dr.extend_.improve_.Pupil pupil = new com.dr.extend_.improve_.Pupil();
        pupil.name = "小明~";
        pupil.age = 13;
        pupil.setScore(50);
        pupil.testing();
        pupil.info();

        System.out.println("=================");
        //大学生考试
        com.dr.extend_.improve_.Graduate graduate = new com.dr.extend_.improve_.Graduate();
        graduate.name = "大明~";
        graduate.age = 23;
        graduate.setScore(80);
        graduate.testing();
        graduate.info();
    }
}
