package com.dr.object_;

public class ToString {
    //介绍toString方法
    public static void main(String[] args) {

        /*
        Object的toString()源码
        //(1)getClass().getName()类的全类名(包名+类名)
        //(2)Integer.toHexString(hashCode()) 将对象的hashCode值转成16进制字符串
        public String toString() {
            return getClass().getName() + "@" + Integer.toHexString(hashCode());
        }
         */

        Monster monster = new Monster("小妖怪", "巡山的", 1000);
        System.out.println(monster.toString() + "  hash码值为：" + monster.hashCode());

        System.out.println("\n=======直接输入对象========");
        System.out.println(monster);
    }
}

class Monster{
    private String name;
    private String job;
    private double sal;

    public Monster(String name, String job, double sal) {
        this.name = name;
        this.job = job;
        this.sal = sal;
    }

    @Override
    public String toString() {//重写一般是把对象的属性值输出，当然也可以自己定制
        //重写toString方法，如果直接输入对象会默认调用toString方法
        return "Monster{" +
                "name='" + name + '\'' +
                ", job='" + job + '\'' +
                ", sal=" + sal +
                '}';
    }
}