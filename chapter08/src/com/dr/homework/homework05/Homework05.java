package com.dr.homework.homework05;

public class Homework05 {
    public static void main(String[] args) {

        Empolyee worker = new Worker("张三", 5000,12);
        worker.printSal();//打印工人的全年工资

        Empolyee teacher = new Teacher("李四", 8000,13);
        ((Teacher)teacher).setClassSal(1000);
        ((Teacher)teacher).setClassDay(360);
        ((Teacher)teacher).printSal();//向下转型，但是实际上没有必要，因为属性才是看编译类型，运行看对象

        Empolyee scientist = new Scientist("王五", 10000,15);
        ((Scientist)scientist).setBonus(2000);//这里需要向下转型才能设置scientist的奖金属性
        scientist.printSal();//打印科学家的全年工资,这里是调用不了,这里就理解错误了，是可以的
        //因为运行的时候看运行类型就好了，算是一个实践中遇到的坑，属性才看编译类型


    }
}
