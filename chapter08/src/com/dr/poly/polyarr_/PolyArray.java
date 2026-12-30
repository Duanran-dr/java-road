package com.dr.poly.polyarr_;

public class PolyArray {
    //题目详见笔记中多态数组例题
    public static void main(String[] args) {
        Person[] person = new Person[5];

        person[0] = new Person("jack",20);
        person[1] = new Student("jack",18,100);
        person[2] = new Student("smith",19,30.1);
        person[3] = new Teacher("scott",30,20000);
        person[4] = new Teacher("king",50,25000);

        //循环遍历数组，调用say方法
        for (int i = 0; i < person.length; i++) {
            //老师提示:person[i]编译类型是 Person，运行类型是是根据实际情况有JVM来判断
            System.out.println(person[i].say());;//动态绑定机制
        }
    }
}

