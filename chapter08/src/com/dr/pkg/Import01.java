package com.dr.pkg;

import java.util.Arrays;

//注意：
//韩顺平建议：我们需要使用到哪一个类，就导入哪个类即可，不建议使用*导入
//import java.util.Scanner;//表示只会引入java.util包中的Scanner类
//import java.util.*;//表示引入java.util包中的所有类

public class Import01 {
    public static void main(String[] args) {

        //使用系统提供的 Arrays 完成 数组排序
        int[] arr = {1,4,-2,9,5};
        //对其进行排序
        //传统方法是，自己编写排序(冒泡)
        //系统是提供了相关的类，可以方便完成 Arrays
        Arrays.sort(arr);
        //打印数组
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
