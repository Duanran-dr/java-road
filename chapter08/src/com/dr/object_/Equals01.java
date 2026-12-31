package com.dr.object_;

public class Equals01 {
    public static void main(String[] args) {
        //注意：只有重新开辟新的空间才会有新的对象的地址产生
        /*
        "==" 既可以判断基本类型，又可以判断引用类型
        如果是判断基本类型，那么是判断值是否相等
        如果是判断引用类型，那么是判断地址是否相等
         */
        A a = new A();
        A b = a;
        A c = b;
        System.out.println(a == c);//true
        System.out.println(b == c);//true

        B bObj = a;
        System.out.println(bObj == c);//true

        //equals 源码如何查看
        //将光标放在equals上直接用 crtl + B
        //如果没法查看需要配置，在文件 -> 项目结构 -> SDK中去配置
        "hello".equals("abc");
    }


}

class B {}
class A extends B{}
