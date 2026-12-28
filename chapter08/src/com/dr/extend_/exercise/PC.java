package com.dr.extend_.exercise;

public class PC extends Computer{
    private String brand;

    public PC(String cpu, int memory, int disk, String brand) {
        super(cpu, memory, disk);
        this.brand = brand;
    }
    public void printInfo(){
        System.out.println("PC信息如下：");
        System.out.println(getDetail() + " brand:" + brand);//这种使用父类中的方法会很常用
    }
}
