import java.util.Scanner;

public class Homework {
        public static void main(String[] args){

        }
}

class Homework20261214{
    public static void main(String[] args){
        char c1 = '\n';//换行
        char c2 = '\t';//制表符
        char c3 = '\r';//回车
        char c4 = '\\';//反斜杠
        char c5 = '1';
        char c6 = '2';
        char c7 = '3';
        System.out.println(c1 + c2 + c3 + c4);//实际上是打印出ASCII码的和
        System.out.println(c2);
        System.out.println(c4);
        System.out.println(c5);//打印出来的始终都是单个字符
        System.out.println(c6);
        System.out.println(c7);
        //编程，保存两本书名，用+拼接，看效果。保存两个性别，
        //用加号拼接，看效果。保存两本书价格，用加号拼接，看效果
        String book1 = "天龙八部";
        String book2 = "笑傲江湖";
        System.out.println(book1 + book2);//输出天龙八部笑傲江湖
        char gender1 = '男';
        char gender2 = '女';
        System.out.println(gender1 + gender2);//输出一个男对应的字符码值和女的字符码值相加的一个数字
        double price1 = 123.56;
        double price2 = 100.11;
        System.out.println(price1 + price2);//输出123.56 + 100.11
        /*
        姓名 年龄 成绩 性别 爱好
        xx   xx  xx   xx  xx
        要求:
        1)用变量姓名、年龄、成绩、性别、爱好存储
        2)使用+
        3)添加适当的注释添加转义字符
        4)使用一条语句输出
        */
        String name = "jack";
        int age = 18;
        double score = 80.5;
        char gender = '男';
        String hobby = "coding";
        //输出信息可以换行输出
        System.out.println("姓名\t年龄\t成绩\t性别\t爱好\n" + name +
                "\t" + age + "\t" + score + "\t" + gender + "\t" + hobby);

        //假如还有59天放假，问:合xx个星期零xx天
        int day = 59;
        int week = day / 7;
        int leftdays = day % 7;
        System.out.println(day + "天 合" + week + "个星期零" + leftdays + "天");

        /*
        定义一个变量保存华氏温度，华氏温度转换摄氏温度的公式为:5/9*(华氏
        温度-100),请求出华氏温度对应的摄氏温度。[234.5]
        */
        double f = 234.5;
        double c = 5.0 / 9 * (f - 100);//这是一个坑，必须要是5.0，考虑数学公式和Java语言的特性
        System.out.println("华氏温度" + f + "对应的摄氏温度是" + c);
    }
}

class Homework20261217{
    public static void main(String[] args){
        //需求：
        //输入保国同志的芝麻信用分:
        //如果:
        //1.信用分为100分时，输出信用极好;
        //2.信用分为(80，99]时，输出 信用优秀;
        //3.信用分为[60,80]时，输出 信用一般;
        //4.其它情况，输出信用不及格
        //5.请从键盘输入保国的芝麻信用分，并加以判断
        Scanner myScanner = new Scanner(System.in);
        System.out.println("请输入一个信用分(1-100)：");
        //思考：如果输入的不是数字，会发生什么错误，加入输入一个hello
        //这里后面可以用异常处理机制搞定
        double creditScore = myScanner.nextDouble();//注：用double会存在边界隐患，99.5会调入不及格这个区间
        if(creditScore <= 100 || creditScore >= 1) {
            if (creditScore == 100) {
                System.out.println("信用极好");
            } else if (creditScore > 80 && creditScore <= 99) {
                System.out.println("信用优秀");
            } else if (creditScore >= 60 && creditScore <= 80) {
                System.out.println("信用一般");
            } else {
                System.out.println("信用不及格");
            }
        }else{
            System.out.println("输入的信用分有误");
        }
    }
}

class Homework20261217a{
    public static void main(String[] args){
        //参加歌手比赛，如果初赛成绩大于8.0进入决赛，否则提示淘汰。
        //并且根据性别提示进入男子组或女子组。
        //输入成绩和性别，进行判断和输出信息。
        Scanner myScanner = new Scanner(System.in);
        System.out.println("请输入该歌手成绩：");
        double score = myScanner.nextDouble();
        System.out.println("请输入该歌手性别：");
        char gender = myScanner.next().charAt(0);//先获取一个字符串，再取第一个数
        if(gender != '男' && gender != '女') {
            System.out.println("输入性别有误，请重新输入男或者女");
        }else {
            if (score > 8.0) {
                if (gender == '男') {
                    System.out.println("进入男子组决赛");
                } else {
                    System.out.println("进入女子组决赛");
                }
            } else {
                System.out.println("对不起，你被淘汰了");
            }
        }
    }
}//这个代码是直接完整的输入成绩和性别再进行判断
 //如果先判断成绩，如果不进入决赛那么直接淘汰会不会好一点

class Homework20261217b{
    public static void main(String[] args){
        //出票系统:根据淡旺季的月份和年龄，打印票价
        //4-10为旺季，成人18-60票价60，儿童<18,票价半价，老人>60，票价1/3；
        //淡季，成人40，其他20
        Scanner myScanner = new Scanner(System.in);
        System.out.println("请输入月份：");
        int month = myScanner.nextInt();
        System.out.println("请输入年龄：");
        int age = myScanner.nextInt();
        if(month >= 4 && month <= 10){
            if(age >=18 && age <=60){
                System.out.println("您为成人，票价为60");
            }else if(age < 18){
                System.out.println("您为儿童，票价为30");
            }else if(age > 60){
                System.out.println("您为老人，票价为20");
            }
        }else if(month >= 1 && month <= 3 || month >= 11 && month <= 12){
            if(age >=18 && age <= 60){
                System.out.println("您为成人，票价为40");
            }else if(age < 18){
                System.out.println("您为儿童，票价为20");
            }else if(age > 60){
                System.out.println("您为老人，票价为20");
            }
        }else{
            System.out.println("输入的月份有误,请重新输入1-12的数字");
        }
    }
}

class Homework20261220{
    public static void main(String[] args){
        System.out.println("=====第一题=====");//打印一个提示语句
        //使用数组存入大写的A-Z，并用循环输出出来
        char[] ch = new char[26];
        ch[0] = 'A';
        for(int i = 1;i<ch.length;i++){
            ch[i] = (char)(ch[i-1] + 1);
        }
        /*
        for(int i = 1;i<ch.length;i++){
            ch[i] = (char)('A' + i);
        }代码可以优化成这样
         */
        for(int i = 0;i < ch.length;i++){
            System.out.print(ch[i] + " ");//打印一个空字符数据排列更美观
        }

        System.out.println("\n" + "=====第二题=====");//打印一个提示语句
        //使用数组存入5个数，找出最大值和最大值的下标
        int[] arr = new int[]{4,-1,9,10,23};
        int max = arr[0];//假定第一个元素就是最大值
        int maxi = 0;//假定第一个元素的下标就是最大值的下标
        for(int i = 1;i < arr.length;i++){
            if(arr[i] > max){//如果最大值小于数组中的值
                max = arr[i];//重新定义最大值
                maxi = i;
            }
        }
        System.out.println("数组中最大值是"+ max +"，他的下标是"+ maxi);



    }
}

class Homework20261221{
    //输出一个10行的杨辉三角
    //每一行的数字个数和行数相等，这是创建数组的时候就要考虑到的
    public static void main(String[] args){
        Scanner myScanner = new Scanner(System.in);
        System.out.println("请输入行数：");
        int row = myScanner.nextInt();//输入选择打印一个多少行的杨辉三角
        int[][] yangHui = new int[row][];
        for(int i = 0; i < yangHui.length; i++){
            yangHui[i] = new int[i + 1];
            yangHui[i][0] = 1;
            yangHui[i][yangHui[i].length - 1] = 1;
            for(int j = 0; j < yangHui[i].length; j++){
                //if(j == 0 || j == yangHui[i].length - 1)
                //yangHui[i][j] = 1;
                if(j > 0 && j < yangHui[i].length - 1){
                    yangHui[i][j] = yangHui[i - 1][j - 1] + yangHui[i - 1][j];
                }
            }
        }//创建杨辉三角
        System.out.println("====="+ row +"行杨辉三角=====");
        for(int i = 0; i < yangHui.length; i++){
            /*for(int k = 0; k < yangHui.length - i; k++){
                System.out.print(" ");
            }//打印空格,但是打印行数多了容易对不齐
            */
            for(int j = 0; j < yangHui[i].length; j++){
                System.out.print(yangHui[i][j] + " ");
            }//打印数字
            System.out.println();//打印完一行后换行
        }//打印杨辉三角
    }
}

class Homework20261221important{
    //实现在一个有序数组中插入一个数字，并且数组仍有序，当中有一个方法很牛
    public static void main(String[] args){
        int[] arr = new int[]{10,12,45,90};//先创建一个有序的数组
        int[] arrAdd = new int[arr.length + 1];
        Scanner myScanner = new Scanner(System.in);
        System.out.println("请输入要插入的数：");
        int num = myScanner.nextInt();//接收要插入的数
        int index = 0;//找到num所对应的下标，index要定义为0
        for(int i = 0; i < arr.length; i++){
            if(num >= arr[i]){//其实可以判断num <= arr[i]来优化更好
                index = i + 1;
            }//如果没有经过if语句，index就还是0，则num比数组中的所有元素都小，放在数组的开头
        }//找到num所对应的下标
        for(int i = 0; i < arrAdd.length; i++){
            if(i < index){
                arrAdd[i] = arr[i];
            }else if(i == index){
                arrAdd[index] = num;
            }else{
                arrAdd[i] = arr[i - 1];
            }
            /*
            //代码可以优化，有一个很牛的跳过需要插入的那个索引的值的方法
            for(int i = 0; i < arrAdd.length; i++){
                if(i == index){
                    arrAdd[i] = num;
                    continue;
                }
                arrAdd[i] = arr[i - 1];
            }
            还有一个一步到位的方法,很牛：
            for(int i = 0,j = 0;i < arrAdd.length; i++){
                if(i != index){
                    arrAdd[i] = arr[j];
                    j++;
                }else{
                    arrAdd[i] = num;
                }//i表示新数组的索引，j表示原数组的索引，i是一直要变的，j只会在i != index时变,很巧妙
            }//直接实现了插入数字并保持数组有序，需要仔细理一下，很牛，这就是编程思想
             */
        }
        arr = arrAdd;
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }//打印新数组
    }
}

class Homework20261223{
    public static void main(String[] args){
        AA a = new AA();
        if(a.isOdd(1)){//这样使用返回的布尔值以后会看到很多
            System.out.println("是奇数");
        }else{
            System.out.println("是偶数");
        }//调用isOdd方法判断一个数是奇数还是偶数
        a.printString(4,4,"#");//调用printString方法打印字符
    }
}


class AA{
    /*
    将AA类作为一个方法类，创建并存放各种方法
     */
    //编写类AA，有一个方法:判断一个数是奇数odd还是偶数，返回boolean
    //思路：
    /*
    1.方法的返回类型：boolean
    2.方法的名字：isOdd
    3.方法的形参：(int num)
    4.方法体：判断num是奇数还是偶数，返回结果
     */
    public boolean isOdd(int num){
        if(num % 2 != 0){
            return true;
        }else{
            return false;
        }
        //可以用三元运算符
        //num % 2 != 0 ? true : false;
    }

    //根据行、列、字符打印对应行数和列数的字符，比如:行:4，列:4，字符#，则打印相应的效果
    public void printString(int hang,int lie,String str){
        for(int i = 0; i < hang; i++){
            for(int j = 0;j < lie; j++){
                System.out.print(str);
            }
            System.out.println();
        }
    }
}