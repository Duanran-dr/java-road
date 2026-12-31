package com.dr.poly.polyarr_;

public class PolyArray {
    //题目详见笔记中多态数组例题
    //多态数组和instanceof判断和for循环遍历数组都用到
    //多态数组使得代码维护性大大提高了
    public static void main(String[] args) {
        Person[] person = new Person[5];

        person[0] = new Person("jack",20);
        person[1] = new Student("merry",18,100);
        person[2] = new Student("smith",19,30.1);
        person[3] = new Teacher("scott",30,20000);
        person[4] = new Teacher("king",50,25000);

        //循环遍历数组，调用say方法
        for (int i = 0; i < person.length; i++) {
            //老师提示:person[i]编译类型是 Person，运行类型是是根据实际情况有JVM来判断
            System.out.println(person[i].say());//动态绑定机制
            //这里使用instanceof 类型判断 + 向下转型解决
            if(person[i] instanceof Student){
                Student student = (Student)person[i];
                student.study();
            } else if (person[i] instanceof Teacher) {
                Teacher teacher = (Teacher) person[i];
                teacher.teach();
            } else if (person[i] instanceof Person) {
                //不做判断，而且person需要放在后面检查，因为他是Student和Teacher的父类
            } else {
                System.out.println("你的类型有误，请自己检查...");
            }


        }
    }
}

