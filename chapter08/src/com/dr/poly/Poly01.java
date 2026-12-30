package com.dr.poly;

public class Poly01 {
    public static void main(String[] args) {
        Master tom = new Master("汤姆");
        Dog dog = new Dog("大黄");
        Bone bone = new Bone("大棒骨");
        tom.feed(dog,bone);

        System.out.println("================");
        Cat cat = new Cat("jerry");
        Fish fish = new Fish("大黄鱼");
        tom.feed(cat,fish);

        //前面的代码也不需要更改，因为dog和cat都是animal的子类，父类的引用可以指向子类
        //
        System.out.println("=====利用多态解决=======");
        //利用对象的多态来解决
        Animal animal = new Dog("大黄");
        Food food = new Bone("大棒骨");
        tom.feed(animal,food);

    }

    //如果动物很多，食物很多
    //feed方法很多，不利于管理
    //Pig --> rice
    //Tiger --> meat
    //...
    //代码的复用性不高，不利于代码的维护 --> 引出多态
}
