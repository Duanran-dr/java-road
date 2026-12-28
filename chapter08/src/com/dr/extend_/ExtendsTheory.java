package com.dr.extend_;

/**
 * 讲解继承的本质
 */
public class ExtendsTheory {
    public static void main(String[] args) {
        Son son = new Son();//内存的布局
        //这时要按照查找关系来返回信息
        //(1)首先看子类是否有这个属性
        //(2)如果子类有这个属性，而且可以访问，那就返回信息
        //(3)如果子类没有这个属性，那么就看父类有没有这个属性(如果父类有这个属性，并且可以访问，就返回信息)
        //(4)如果父类没有就按照(3)的规则，继续找上级父亲，直到Object
        System.out.println(son.name);//大头儿子
        //System.out.println(son.age);//39，因为子类没有age属性，所以会去父类找，父类有age属性，所以返回信息
        System.out.println(son.getAge());//如果属性是私有的，只能通过公有的办法来访问
        System.out.println(son.hobby);//旅游
    }
}

class Grandpa{
    String name = "大头爷爷";
    String hobby = "旅游";
}
class Father extends Grandpa{
    String name = "大头爸爸";
    private int age = 39;
    public int getAge(){
        return age;
    }
}
class Son extends Father{
    String name = "大头儿子";
}
