package com.dr.poly.detail;

public class PolyDetail03 {
    public static void main(String[] args) {

        //instanceOf 比较操作符，用于判断对象的 运行类型 是否为XX类型或XX类型的子类型
        BB bb = new BB();
        System.out.println(bb instanceof BB);//true
        System.out.println(bb instanceof AA);//true

        //aa 编译类型是 AA，运行类型是 BB
        AA aa = new BB();
        System.out.println(aa instanceof AA);//true
        System.out.println(aa instanceof BB);//true

        Object object = new Object();
        System.out.println(object instanceof AA);//false
        String str = "hello";
        //System.out.println(str instanceof AA);//不行，要报错
        System.out.println(str instanceof Object);//true
    }
}

class AA {}//父类
class BB extends AA{}//子类