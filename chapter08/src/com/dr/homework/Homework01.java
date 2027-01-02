package com.dr.homework;

public class Homework01 {
    // 定义一个Person类{name,age,job),初始化Person 对象数组，
    // 有3个person对象，并按照age 从大到小进行排序，提示，使用冒泡排序Homework01.java
    public static void main(String[] args) {
        Person[] persons = new Person[3];
        //persons[0] = persons("jack",10,"厨师");//这里写成这样写错了
        persons[0] = new Person("jack",10,"厨师");
        persons[1] = new Person("milan",20,"出租车司机");
        persons[2] = new Person("tom",30,"送外卖");

        sortByAgeDesc(persons);//用方法按照年龄从大到小排序

        //输出persons数组
        for (int i = 0; i < persons.length; i++) {
            System.out.println("persons name:" + persons[i].getName() + " persons age:" +
                    persons[i].getAge() + " persons job:" + persons[i].getJob());
        }

    }

    public static void sortByAgeDesc(Person[] persons){
        Person tmp = null;

        //使用冒泡排序
        for (int i = 0; i < persons.length - 1; i++) {
            for(int j = 0;j < persons.length  - 1 - i; j++){
                if(persons[j].getAge() < persons[j + 1].getAge()){
                    tmp = persons[j];
                    persons[j] = persons[j + 1];
                    persons[j + 1] = tmp;
                }
            }
        }
    }

}

class Person{

    private String name;
    private int age;
    private String job;

    public Person(String name, int age, String job) {
        this.name = name;
        this.age = age;
        this.job = job;
    }

    public void way(Person[] p){
        Person tmp = null;

        //使用冒泡排序
        for (int i = 0; i < p.length - 1; i++) {
            for(int j = 0;j < p.length  - 1 - i; j++){
                if(p[i].getAge() < p[i + 1].getAge()){
                    tmp = p[i];
                    p[i] = p[i + 1];
                    p[i + 1] = tmp;
                }
            }
        }
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", job='" + job + '\'' +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }
}
