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