import java.util.Random;
import java.util.Scanner;//import将java中别的包的类引入进来

public class GuessNumber {
    public static void main(String[] args) {
        Random random = new Random();//java核心概念，创建一个random的对象
        int number = random.nextInt(100) + 1;//生成一个1~100的随机数
        Scanner scanner = new Scanner(System.in);//创建一个scanner的对象

        System.out.println("我已经生成了一个1~100的数字，来猜猜看吧");

        int count = 0;
        int chance = 5;
        while(true){
            System.out.print("请输入一个你猜的数字：");//打印之后不换行

            if(!scanner.hasNextInt()){
                System.out.println("请输入一个整数！");
                scanner.next();//将坏输入读取之后丢掉
                continue;//跳过本次循环剩余部分直接进入下一轮
            }//判断输入是否为整数

            int guess = scanner.nextInt();//输入一个猜的数字

            if(guess < 1|| guess > 100){
                System.out.println("请输入一个1~100的数字");
                continue;
            }//判断输入是否在1~100之间

            count++;//每猜一次便计数一次
            if(number > guess) {
                System.out.println("你猜的数字偏小");
            } else if(number < guess) {
                System.out.println("你猜的数字偏大");
            } else {
                System.out.println("恭喜你，猜对了!" + "目标数字就是" + number + "你总共猜了" + count + "次");
                break;//猜对了就退出循环.break应该在循环里面
            }

            if(count >= chance){
                System.out.println("你已经猜了5次了，游戏结束！" + "目标数字就是" + number);
                break;
            }else {
                System.out.println("你还有" + (chance - count) + "次机会");
            }
        }
        scanner.close();//关闭scanner对象
    }
}
