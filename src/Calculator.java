import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){
        Scanner myScanner = new Scanner(System.in);
        while(true){
            //System.out.println("请输入第一个数：");
            //double num1 = myScanner.nextDouble();//如果输入的不是数字怎么办
            System.out.println("请输入第一个数（输入 q 退出）：");
            if (!myScanner.hasNextDouble()) {
                String token = myScanner.next();
                if (token.equals("q")) {
                    System.out.println("已退出计算器");
                    break;
                }
                System.out.println("请输入数字！");//提示用户输入数字
                continue;//跳过当前循环，进入下一次循环
            }//如果输入的不是数字，继续循环,这是优化的一截代码
            double num1 = myScanner.nextDouble();//输入第一个数
            System.out.println("请输入运算符（输入q退出）：");
            char op = myScanner.next().charAt(0);//输入运算符
            if(op != '+' && op != '-' && op != '*' && op != '/' && op != 'q') {
                System.out.println("运算符有误，请重新输入");
                continue;
            }
            if(op != 'q'){
                System.out.println("请输入第二个数：");
                if(!myScanner.hasNextDouble()){
                    myScanner.next();
                    System.out.println("请输入数字！");
                    continue;
                }
                double num2 = myScanner.nextDouble();//扫描接收第二个数
                    switch (op) {
                        case '+':
                            System.out.println(num1 + "" + op + num2 + "=" + (num1 + num2));
                            break;
                        case '-':
                            System.out.println(num1 + "" + op + num2 + "=" + (num1 - num2));
                            break;
                        case '*':
                            System.out.println(num1 + "" + op + num2 + "=" + (num1 * num2));
                            break;
                        case '/':
                            if (num2 != 0.0) {
                                System.out.println(num1 + "" + op + num2 + "=" + (num1 / num2));
                            } else {
                                System.out.println("输入有误，除数不能为零，请重新输入");
                            }
                            break;
                    }
            }else{
                System.out.println("已退出计算器，欢迎下次使用");
                break;
            }
        }
        myScanner.close();//关闭Scanner对象
    }
}
