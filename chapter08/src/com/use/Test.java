package com.use;

import com.xiaoqiang.Dog;

/*
常用的包：
java.lang//lang包是基本包，默认引入，不需要再引入
java.util//util包，系统提供的工具包，工具类，使用Scanner
java.net//网络包，网络开发
java.awt//是做java的界面开发，GUI
 */
public class Test {
    /*
    1.包的本质，其实就是创建不同的文件夹/目录来保存类文件
    2.包的命名规则：包只能包含数字、字母、下划线、小圆点，但不能用数字开头，不能是关键字或者保留字
      包的命名规范：一般是小写字母+小圆点
      com.公司名.项目名.业务模块名
     */
    public static void main(String[] args) {
        Dog dog = new Dog();
        System.out.println(dog);//com.xiaoqiang.Dog@3b07d329

        com.xiaoming.Dog dog1 = new com.xiaoming.Dog();
        System.out.println(dog1);//com.xiaoming.Dog@404b9385
    }
}
