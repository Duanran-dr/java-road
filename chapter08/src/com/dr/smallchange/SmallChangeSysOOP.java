package com.dr.smallchange;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class SmallChangeSysOOP {
    //完成各个功能
    //1.先完成显示菜单，并可以选择
    //2.完成零钱通明细
    //3.完成收益入账
    //4.消费
    //5.退出

    //定义相关的变量
    boolean loop = true;
    Scanner scanner = new Scanner(System.in);
    String key = "";


    //2.完成零钱通明细
    //老韩思路，(1)可以把收益入账和消费，保存到数组(2)可以使用对象(3)简单的话可以使用String拼接
    String details = "---------------------零钱通明细-------------------";//这里用String来拼接实现


    //3.完成收益入账 完成功能驱动程序员增加新的变化和代码
    // 老韩思路，定义新的变量
    double money = 0;
    double balance = 0;
    Date date = null;//date 是 java.util.Date 类型，表示日期
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");//可用于日期格式化

    //4.消费
    //定义新变量，保存消费的原因
    String note = "";

    //先显示菜单，并且可以选择
    public void mainMenu(){
        do{

            System.out.println("\n============选择零钱通菜单==============");
            System.out.println("\t\t\t1  零钱通明细");
            System.out.println("\t\t\t2  收益入账");
            System.out.println("\t\t\t3  消费");
            System.out.println("\t\t\t4  退     出");

            System.out.println("请选择(1-4)");
            key  = scanner.next();

            //使用switch来控制输入
            switch(key){
                case "1":
                    this.detail();
                    break;
                case "2":
                    this.income();
                    break;
                case "3":
                    this.pay();
                    break;
                case "4":
                    this.exit();
                    break;
                default:
                    System.out.println("选择有误，请重新选择");
            }
        }while(loop);
    }

    //完成零钱通明细
    public void detail(){
        System.out.println(details);
    }
    //完成收益
    public void income(){
        System.out.print("收益入账金额：");
        money = scanner.nextDouble();
        //money 需要校验，不可能输入一个-100然后显示的是收益入账
        if(money <= 0) {
            System.out.println("收益应为正，请重新输入");
            return;
        }
        balance += money;//余额累加money
        date = new Date();//获取当前日期
        details += "\n收益入账\t+" + money + "\t" + sdf.format(date) + "\t" + balance;
    }

    //消费
    public void pay(){
        System.out.print("消费金额：");
        money = scanner.nextDouble();

        //也需要校验金额，如果只有500块，那么消费600块是不允许的
        if(money > balance || money <= 0){
            System.out.println("你的消费金额应该在 0-" + balance);
            return;
        }

        System.out.print("消费原因：");
        note = scanner.next();
        balance -= money;

        //拼接消息到details
        date = new Date();//获取当前日期
        details += "\n" + note + "\t-" + money + "\t" + sdf.format(date) + "\t" + balance;
    }

    //退出
    public void exit(){

        String choice = "";
        System.out.println("是否确认退出 y/n");
        //用while循环判断是否确认退出
        while (true){

            choice = scanner.next();
            if("y".equals(choice) || "n".equals(choice)){
                break;
            }
            System.out.println("请重新输入 y/n");
        }
        if("y".equals(choice)){
            loop = false;
        }
    }
}
