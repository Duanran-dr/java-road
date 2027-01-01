package com.dr.smallchange;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class SmallChangeSys {

    //化繁为简
    //1.先完成菜单显示，并可以选择菜单，给出相应的提示
    //2.完成零钱通明细
    //3.完成收益入账
    //4.完成消费
    //5.零钱通退出确认
    public static void main(String[] args) {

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


        do{

            System.out.println("\n============零钱通菜单==============");
            System.out.println("\t\t\t1  零钱通明细");
            System.out.println("\t\t\t2  收益入账");
            System.out.println("\t\t\t3  消费");
            System.out.println("\t\t\t4  退     出");

            System.out.println("请选择(1-4)");
            key  = scanner.next();

            //使用switch来控制输入
            switch(key){
                case "1":
                    System.out.println(details);
                    break;
                case "2":
                    System.out.print("收益入账金额：");
                    money = scanner.nextDouble();
                    //money 需要校验，不可能输入一个-100然后显示的是收益入账
                    if(money <= 0) {
                        System.out.println("收益应为正，请重新输入");
                        break;
                    }
                    balance += money;//余额累加money
                    date = new Date();//获取当前日期
                    details += "\n收益入账\t+" + money + "\t" + sdf.format(date) + "\t" + balance;
                    break;
                case "3":
                    System.out.print("消费金额：");
                    money = scanner.nextDouble();

                    //也需要校验金额，如果只有500块，那么消费600块是不允许的
                    if(money > balance || money <= 0){
                        System.out.println("你的消费金额应该在 0-" + balance);
                        break;
                    }

                    System.out.print("消费原因：");
                    note = scanner.next();
                    balance -= money;

                    //拼接消息到details
                    date = new Date();//获取当前日期
                    details += "\n" + note + "\t-" + money + "\t" + sdf.format(date) + "\t" + balance;

                    break;
                case "4":
                    //(1)定义一个变量 choice，接收用户的输入
                    //(2)使用while + break，来处理接收到的输入时 y 或者 n
                    //(3)退出while后，再判断choice是y还是n，就可以决定是否退出
                    //(4)建议一段代码，完成一个小功能，尽量不要混在一起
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
                    break;//防止case穿透的


//                    System.out.println("你确定要退出吗？y/n");
//                    String choice = scanner.next();
//                    if("y".equals(choice)){
//                        System.out.println("已退出零钱通收益系统");
//                        loop = false;//将loop置成false就可以退出了
//                    }else if("n".equals(choice)){
//                        continue;
//                    }else{
//                        System.out.println("请重新输入y/n");
//                        continue;
//                    }
                default:
                    System.out.println("选择有误，请重新选择");
            }
        }while(loop);

        System.out.println("--------------已退出零钱通系统---------------");
    }
}
