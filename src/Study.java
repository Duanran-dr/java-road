import java.util.Scanner;

public class Study {
    public static void main(String[] args) {

        System.out.println("书名\t作者\t价格\t销量\n三国\t罗贯中\t120\t1000");
    }
}

class Charname {
    /*
    关于字符型数据的细节
    打印字符类型的数据的时候，只需要分清楚最终打印出来的是字符还是字符对应的ASCII码，
    进而就可以知道如何写代码
    */
    public static void main(String[] args) {
        char xing = '段';
        char ming = '然';
        char xingnum = 27573;
        char mingnum = 28982;
        char c2 = 'b' + 1;
        System.out.println((int)xing);//打印出自己姓氏的ASCII码
        System.out.println((int)ming);//打印出自己名字的ASCII码
        System.out.println((int)(xing + ming));//打印出姓名的ASCII码
        System.out.println(xingnum);
        System.out.println(mingnum);//打印出自己的姓名
        System.out.println(ming);
        //System.out.println("" + (char)xingnum + (char)mingnum);//打印出自己的姓名,通过加一个空字符串的形式
        System.out.println(xing + "" + ming);//如果不加中间的字符串，那么打印出来就是两个字符的ASCII码
        //System.out.println((char)xingnum + "" + (char)mingnum);//打印出自己的姓名
        //System.out.println(String.valueOf((char)xingnum) + (char)mingnum);//打印出自己的姓名
        //System.out.println(new String(new char[]{(char)xingnum, (char)mingnum}));//打印出自己的姓名
        System.out.println(c2);//c2是一个字符，中文是Unicode的码点，不是ASCII
    }
}

class AutoConverDetail {
    //自动转换的细节
    public static void main(String[] args){
        //编写一个main方法
        //细节1：有多种类型的数据混合运算时，
        //系统首先自动将所有数据转换成容量最大的那种数据类型，然后再进行计算
        int n1=10;//ok
        float d1 = n1 + 1.1F;//对 n1+ 1.1 => 结果类型是 float
        //float d1 = n1 + 1.1;//错误 n1 + 1.1 => 结果类型是 double
        //double d1 = n1 + 1.1;// n1 + 1.1 => 结果类型是 double
        //细节2：当我们把精度(容量)大 的数据类型赋值给精度(容量)小的数据类型时，
        //就会报错，反之就会进行自动类型转换。
        //int n2 = 1.1;//错误 double -> int
        //细节3：(byte，short)和 char之间不会相互自动转换
        //当把具体数赋给 byte 时，(1)先判断该数是否在byte范围内，如果是就可以
        byte b1 = 10;//对，-128-127
        int n2 = 1;//n2是int类型
        //byte b2 = n2;//错，如果是变量类型赋值，需要判断类型
        //char c1 = b1;//错误，byte 类型不能自动转化为 char
        //细节4：byte、 short、char，它们三者可以计算，在计算时首先转换为int类型
        byte b2 = 1;
        byte b3 = 2;
        short s1 = 2;
        //short s2 = b2 + s1;//错，b2 + s1 => int
        int s2 = b2 + s1;//对，b2 + s1 => int
        //byte b4 = b2 + b3;//错，b2 + b3 =>int
        //细节5：boolean不参与转换，因为boolean没有对应的ASCII码
        //细节6：自动提升原则:表达式结果的类型自动提升为 操作数中最大的类型
        //看一道题
        byte b4 = 1;
        short s3 = 100;
        int num200 = 1;
        float num300 = 1.1F;
        double num500 = b4 + s3 + num200 + num300;//对，float -> double
    }
}

class ForceConverDetail{
    public static void main(String[] args){
        //强制转换的细节
        //细节1：当进行数据的大小从 大一->小，就需要使用到强制转换
        //细节2.强转符号只针对于最近的操作数有效，往往会使用小括号提升优先级
        //int x = (int)10*3.5+6*1.5;//错误，10*3.5+6*1.5 => double
        int y= (int)(10*3.5+6*1.5);//对，10*3.5+6*1.5 => double
        System.out.println(y);//输出结果为44
        //细节3：char类型可以保存int的常量值，但不能保存int的变量值，需要强转
        //细节4：byte、 short、 char类型在进行运算时，当做int类型处理。
    }
}

class StringToBasic{
    public static void main(String[] args){
        //字符串转基本数据类型
        //会在oop 讲对象和方法的时候会详细讲
        //解读 使用 基本数据类型对应的包装类(parseXX)的相应方法，得到基本数据类型
        String s5 = "123";
        //String->对应的基本数据类型
        int num1 = Integer.parseInt(s5);
        double num2 = Double.parseDouble(s5);
        float num3 = Float.parseFloat(s5);
        long num4 = Long.parseLong(s5);
        byte num5 = Byte.parseByte(s5);
        boolean b = Boolean.parseBoolean("true");
        short num6 = Short.parseShort(s5);
        System.out.println("======================");
        System.out.println(num1);//123
        System.out.println(num2);//123.0
        System.out.println(num3);//123.0
        System.out.println(num4);//123
        System.out.println(num5);//123
        System.out.println(num6);//123
        System.out.println(b);//true
        //怎么把字符串转成字符char
        //细节1：字符串转基本数据类型，需要使用到包装类
        //怎么把字符串转成char -> 含义是将字符串的第一个字符得到
        //解读 s5.charAt(0) 将s5字符串的第一个字符得到，返回值是char类型
        System.out.println(s5.charAt(0)); // 输出结果为1
    }
}

class ArithmeticOperator{
    //编写一个main方法
    public static void main(String[] args){
        //演示算术运算符的使用
        System.out.println(10 / 4);//从数学结果上来看是2.5，但是结果是2，因为10和4都是整数，结果默认是整数
        System.out.println(10.0 / 4);//结果是2.5，类型取运算类型精度最高的类型
        // 注释快捷键是CTRL + /，再次点击就是取消注释
        double d = 10 / 4;//结果是2.0，因为10是int类型，4是int类型，结果是int类型，然后赋值给double类型变量d
        System.out.println(d);
        //接下来讲取模的算法，也就是 % 的算法，取模的算法是求余数的算法
        //他的本质就是除法运算取余数的本质，比如a % b =a - a / b * b,这个公式是重点
        //想要完全理解的话列一下出发运算的竖式计算就可以理解
        System.out.println(10 % 3);//输出结果为1
        System.out.println(-10 % 3);//-10/3等于-3，-3*3等于-9，所以余数等于-10-（-9）=-1
        System.out.println(10 % -3);//10/-3等于-3，-3*-3等于9，所以余数等于10-9=1
        System.out.println(-10 % -3);//-10/-3等于3，3*-3等于-9，所以余数等于-10-(-9)=-1
        //++的使用
        //如果是独立使用，那么前++和后++都是自增
        int i = 10;
        i++;//自增，等价于 i = i + 1；
        ++i;//自增，等价于 i = i + 1；
        System.out.println("i=" + i);//12
        System.out.println(i++ + i);//(1)temp=i(2)i=i+1(3)第二个i变成了13，第一个i还是12,结果是25
        System.out.println(i++ + ++i);//28 13+15=28
        /*
        作为表达式使用(需要注意)
        前++:++i先自增后赋值
        后++:i++先赋值后自增
        */
        int j = 10;
        int k = ++j;//k=11，j=11
        System.out.println("k=" + k + ",j=" + j);//k=11,j=11
        int m = 10;
        int n = m++;//n=10，m=11
        System.out.println("n=" + n + ",m=" + m);//n=10,m=11
    }
}

class ArithmeticOperatorExercise{

    public static void main(String[] args){
        int i = 1;
        i = i++;//规则使用临时变量（1）temp = i，（2）i=i+1，（3）i=temp，所以i=1
        //先创建了1的内存，然后i自增，最后将内存赋给i
        System.out.println(i);//输出结果为1
        int j = 1;
        j = ++j;//（1）j = j + 1 (2)temp = j (3)j = temp，所以j=2，先自增后赋值
        //本质是先将j自增后再创建了2的内存，最后将2的内存赋给j
        System.out.println(j);
    }
}

class AssignOperator{
    //赋值运算符的使用，包含复合赋值运算符的使用
    public static void main(String[] args){
        int a = 10;
        a += 4;//a = a + 4  a=14
        System.out.println(a);//输出14
        a /= 3;//a = a / 3  a=4
        System.out.println(a);//输出4

        //复合赋值运算符会进行类型转换
        byte b = 10;
        b += 4;//实际上等价于b = (byte)(b + 4);
        b++;//也会进行强制类型转换，实质上是b = (byte)(b + 1);
        //这里需要特别注意，如果写成b = b + 4的话，就会报错，
        //因为b + 4的类型是int，而b是byte，不能直接赋值
        System.out.println(b);
    }
}

class TernaryOperator{
    public static void main(String[] args){
        //三元运算符的使用
        //解读：
        //1.a>b，结果是false
        //2.b--，先返回b的值，然后再b-1
        //3.返回的结果是20
        int a = 10;
        int b = 20;
        int result = a > b ? a++ : b--;//这里有一个细节,b先进行赋值，再自减
        System.out.println("max=" + result);//所以result=20
        System.out.println("a=" + a + ",b=" + b);//a=10,b=19
        //如果是a < b,那么结果是10，a=11,b=20
    }
}

class TernaryOperatorDetail{
    public static void main(String[] args){
        //三元运算符的细节
        //表达式1和表达式2要为可以赋给接收变量的类型(或可以自动转换)
        int a = 10;
        int b = 4;
        int res = a > b ? a : b;//int res = a > b ? 1.1 : 3.4; //错误
        System.out.println(res);
        //三元运算符可以转成if--else 语句
        //下面做一个小练习，主要功能是找出三个数中的最大值
        int n1 = 10;
        int n2 = 20;
        int n3 = 30;
        int max1 = n1 > n2 ? n1 : n2;
        int max = max1 > n3 ? max1 : n3;
        System.out.println("max=" + max);//后面可以用更好的方法，比如排序
    }
}

class Input{
    public static void main(String[] args){
        //要求：从控制台接收用户输入 姓名 年龄 薪水
        //解读：
        //1.导入Scanner类所在的包
        //2.创建Scanner对象 用new创建一个对象
        //3.用Scanner相关的方法接收用户输入
        Scanner myScanner = new Scanner(System.in);//创建一个Scanner对象
        System.out.println("请输入姓名：");
        String name = myScanner.next();
        System.out.println("请输入年龄：");
        int age = myScanner.nextInt();
        System.out.println("请输入薪水：");
        double salary = myScanner.nextDouble();
        System.out.println("人的信息如下：");
        System.out.println("姓名=" + name + " 年龄=" + age + " 薪水=" + salary);
    }
}

class BitOperator{
    public static void main(String[] args){
        //位运算符的计算使用
        //2&3 ~-2 ~2 2|3 2^3各自等于多少，分别输出结果
        //1.2的原码 00000000 00000000 00000000 00000010
        //2.3的原码 00000000 00000000 00000000 00000011
        //3.2和3都是正整数，所以原码和补码是相同的，他们三码合一
        //计算器计算是通过补码来计算的，所以2&3的补码是00000000 00000000 00000000 00000010
        //运算结果符号位为0，所以结果为正数，三码合一，结果原码为
        //00000000 00000000 00000000 00000010 结果为2
        System.out.println(2&3);//2
        // -2的原码是 10000000 00000000 00000000 00000010
        // -2的反码是 11111111 11111111 11111111 11111101
        // -2的补码是 11111111 11111111 11111111 11111110
        //取反之后的补码是 00000000 00000000 00000000 00000001
        //因为符号位为0，是一个正数，所以结果为1
        System.out.println(~-2);//1
        // 2的原码是 00000000 00000000 00000000 00000010
        // 2的补码和原码一样 00000000 00000000 00000000 00000010
        //取反之后的补码是 11111111 11111111 11111111 11111101
        //符号位是1，所以是负数，他的反码是 11111111 11111111 11111111 11111100
        //所以结果的原码是 10000000 00000000 00000000 00000011 结果为-3
        System.out.println(~2);//-3，这里初次计算错误，原因在反码求原码的时候将符号位也变换了
        System.out.println(2|3);//3
        System.out.println(2^3);//1

    }

}