package com.dr.extend_.exercise;

public class NotePad extends Computer{
    String color; //颜色
    public NotePad(String cpu, int memory, int disk, String color){
        super(cpu, memory, disk);//使用super调用父类的构造方法，因为父类没有无参构造方法
        this.color = color;
    }
    public void printInfo(){
        System.out.println("NotePad信息如下：");//输出提示信息
        System.out.println(getDetail() + " color:" + color);//输出NotePad的详细信息，借用了父类的getDetail方法
    }

}
