package com.dr.object_;

public class HashCode {
    //介绍hashcode方法
    //同意对象hash码值相同，不同对象hash码值一定不同
    public static void main(String[] args) {
        AA aa1 = new AA();
        AA aa2 = new AA();
        AA aa3 = aa1;

        //测试hashcode方法
        System.out.println("aa1的hashcode码值为：" + aa1.hashCode());
        System.out.println("aa2的hashcode码值为：" + aa2.hashCode());
        System.out.println("aa3的hashcode码值为：" + aa3.hashCode());
    }
}

class AA{

}