package com.dr.encap;

/**
 * 创建程序，在其中定义两个类:Account和AccountTest类体会Java的封装性。
 * Account类要求具有属性:姓名(长度为2位3位或4位)、余额(必须>20)、密码(必须是六位)，
 * 如果不满足，则给出提示信息，并给默认值(程序员自己定)通过setXxx的方法给 Account 的属性赋值。
 * AccountTest类中创建Account对象，并给属性赋值，调用方法验证。
 * 在AccountTest中测试
 */
public class Account {
    //为了封装，将三个属性都设置为private，外部无法直接访问，只能通过方法来访问
    private String name;
    private double balance;
    private String password;

    public Account() {
    }

    public Account(String name, double balance, String password) {
//        this.name = name;
//        this.balance = balance;
//        this.password = password;
        this.setName(name);
        this.setBalance(balance);
        this.setPassword(password);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        int len = name.length();
        if(len >= 2 && len <= 4) {
            this.name = name;
        }else{
            System.out.println("名字长度必须在2到4之间，给默认值无名");
            this.name = "无名";
        }
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if(balance >20) {
            this.balance = balance;
        }else{
            System.out.println("余额必须大于20，给默认值0");
            this.balance = 0;
        }
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        int len = password.length();
        if(len == 6) {
            this.password = password;
        }else{
            System.out.println("密码必须是六位，给默认值123456");
            this.password = "123456";
        }
    }
    //显示账号信息的方法
    public void info(){
        //可以加入权限调用机制，如果身份合法，就显示，如果不合法就不显示
        System.out.println("账号信息 name=" + name + "\tbalance=" + balance + "\tpassword=" + password);
    }
}
