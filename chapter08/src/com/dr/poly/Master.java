package com.dr.poly;

public class Master {
    public String name;
    public Master(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

//    //主人 给 小狗 喂 骨头
//    public void feed(Dog dog,Bone bone){
//        System.out.println("主人 " + name + " 给"+ dog.getName() + " 喂" + bone.getName());
//    }
//    //主人 给 小猫 喂 黄花鱼
//    public void feed(Cat cat,Fish fish){
//        System.out.println("主人 " + name + " 给"+ cat.getName() + " 喂" + fish.getName());
//    }


    //使用多态机制，可以统一的管理主人喂食的问题
    // animal 编译类型是Animal，可以指向(接收)Animal子类的对象
    // food 编译类型是Food，可以指向(接收)Food子类的对象
    public void feed(Animal animal,Food food){
        System.out.println("主人 " + name + " 给"+ animal.getName() + " 喂" + food.getName());
    }//用对象的多态来解决这个问题
}
