package com.dr.override;

public class OverrideExercise {
    public static void main(String[] args) {
        Person person = new Person("小明", 20);
        System.out.println(person.say());
        Student student = new Student("小红", 18, 1001, 99.5);
        System.out.println(student.say());
    }
}
