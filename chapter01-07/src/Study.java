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

class Array{
    public static void main(String[] args){
        //它们的体重分别是3kg,5kg,1kg,3.4kg,2kg,50kg
        //请问这六只鸡的总体重是多少?平均体重是多少?
        //用数组解决
        /*
        使用方式1-动态初始化
            数组的定义数据类型 数组名[]=new 数据类型[大小]
            int a[]=new int[5];//创建了一个数组，名字a,存放5个int
        使用方式2-动态初始化(用于先声明一个数组，当满足某个条件之后再分配内存空间)
            1.先声明数组int a[];或者int[]a;
            语法:数据类型 数组名[];也可以数据类型[] 数组名;
            2.创建数组
            语法:数组名=new 数据类型[]大小;
            a=new int[10];
        使用方式3-静态初始化
            初始化数组
            语法:数据类型数组名[]={元素值,元素值...}
            int a[]={2,5,6,7,8,89,90,34,56},如果知道数组有多少元素，具体值
         */
        double[] hens = {3, 5, 1, 3.4, 2, 50};
        double totalWeight = 0;
        for(int i = 0;i < hens.length; i++){
            totalWeight += hens[i];
            System.out.println("第"+(i+1)+"只鸡的体重是"+hens[i]+"kg");
        }
        System.out.println("总体重是" + totalWeight + "kg" + "平均体重是" +
                totalWeight / hens.length + "kg");

    }
}

class Array02{
    //用数组循环输入值并循环输出值
    public static void main(String[] args){
        double[] scores = new double[5];//定义了一个新数组
        //double[] scores;//声明一个数组
        //scores = new double[5];//创建数组(创建数组的第二个用法)
        Scanner myScanner = new Scanner(System.in);//创建一个Scanner对象
        for(int i = 0;i < scores.length; i++){
            System.out.println("请输入第" + (i+1) + "个元素的值");
            scores[i] = myScanner.nextDouble();
        }//循环输入元素的值
        for(int i = 0;i < scores.length; i++){
            System.out.println("第" + (i+1) + "个元素的值" + "是" + scores[i]);
        }//循环输出元素的值
    }
}

class ArrayDetail{
    public static void main(String[] args){
    /*
    1.数组是多个相同类型数据的组合，实现对这些数据的统一管理
    2.数组中的元素可以是任何数据类型，包括基本类型和引用类型，但是不能混用。
    3.数组创建后如果没有赋值，有默认值int0, short 0, byte 0, long 0,
    float 0.0,double 0.0, char \u0000,boolean false, String null
    4.使用数组的步骤1.声明数组并开辟空间2给数组各个元素赋值3使用数组
    5.数组的下标是从0开始的。
    6.数组下标必须在指定范围内使用，int [] arr=new int[5];则有效下标为 0-4
    否则报:下标越界异常，比如
    数组属引用类型，数组型数据是对象(object)
     */
        //int[] a ={1,2,3.0,4,14,"abc"};//错误，数组元素类型必须相同
        short arr1[];
        arr1 = new short[5];
        for(int i = 0;i < arr1.length;i++){
            System.out.println(arr1[i]);
        }
        char arr2[];
        arr2 = new char[5];
        for(int i = 0;i < arr2.length;i++){
            System.out.println(arr2[i]);
        }
    }
}

class ArrayCopy{
    //演示如何实现数组拷贝，以及数组拷贝的本质
    public static void main(String[] args){
    int[] arr1 = new int[]{10,20,30};//创建一个数组arr1
    int[] arr2 = new int[arr1.length];//开辟一个新的内存空间给arr2，也就是一个新的地址
    for(int i = 0;i < arr1.length;i++){
        arr2[i] = arr1[i];
    }//将arr1的值完全复制到arr2这个数组里面去
    arr2[0] = 100;//修改arr2的第一个元素的值，演示是否受影响
    System.out.println("====arr2=====");
    for(int i = 0;i < arr1.length;i++){
        System.out.println(arr1[i]);
        }//输出arr1的值

    System.out.println("====arr2=====");
    for(int i = 0;i < arr2.length;i++){
            System.out.println(arr2[i]);
        }//输出arr2的值
    }
}

class ArrayReverse{
    //演示如何实现数组反转
    //第一种是利用中间变量实现在同一个数组内反转
    //第二种方法是重新创建一个数组，然后逆序遍历原数组，顺序赋值给新数组（定义一个i，一个j）
    //最后将新数组的地址赋给原数组
    //那么原数组会被垃圾回收机制给处理掉
    public static void main(String[] args){
    int[] arr1 = new int[]{10,20,30,40,50,60};
    int temp = 0;//创建临时变量当中间商
    int len = arr1.length;//获取数组的长度
    for(int i = 0; i < len / 2; i++){//循环遍历数组
        temp = arr1[len - 1 - i];
        arr1[len - 1 - i] = arr1[i];
        arr1[i] = temp;
    }//用临时变量交换首位两个值
        System.out.println("=====反转后的数组为=======");
    for(int i = 0; i < len; i++){
        System.out.print(arr1[i] + "\t");
    }
    }
}

class ArrayAdd{
    //演示实现数组扩容
    //利用创建一个新的数组来实现数组扩容，将原数组的元素复制到新数组中，最后将新数组的地址赋给原数组
    //最后将新数组的地址赋给原数组，旧数组被垃圾回收机制处理掉
    public static void main(String[] args){
    int[] arr = new int[]{1,2,3};
    int[] arrAdd = new int[arr.length + 1];

    for(int i = 0;i < arr.length; i++){
        arrAdd[i] = arr[i];
    }
    arrAdd[arrAdd.length - 1] = 4;
    arr = arrAdd;//将新的数组的地址给原来的数组，旧数组丢弃
    System.out.println("=====添加元素后的数组为=======");
    for(int i = 0; i < arr.length; i++){
        System.out.print(arr[i] + "\t");
    }
    }
}

class ArrayAdd02{
    //连续数组扩容，但是每次只能扩一位
    public static void main(String[] args){
        int[] arr = new int[]{1,2,3};
        Scanner myScanner = new Scanner(System.in);

        while(true) {
            System.out.println("=====是否在数组种添加新元素（y/n）=======");
            if (!myScanner.hasNext("y") && !myScanner.hasNext("n")) {
                myScanner.next();
                System.out.println("输入错误，请重新输入(y/n)");
                continue;
            }//判断下一个输入的是否是y/n
            char chance = myScanner.next().charAt(0);//接收是否要添加的字符
            if(chance == 'n'){
                break;
            }//如果不继续添加，那么退出
            System.out.println("请输入要添加的数字");
            int newnum = myScanner.nextInt();//接收要添加的新的数字

            int[] arrAdd = new int[arr.length + 1];//定义新数组长度是旧数组的长度加1

            for (int i = 0; i < arr.length; i++) {
                arrAdd[i] = arr[i];
            }
            arrAdd[arrAdd.length - 1] = newnum;
            arr = arrAdd;//将新的数组的地址给原来的数组，旧数组丢弃
            System.out.println("=====扩容后的数组为=======");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + "\t");
            }
            System.out.println();
        }
        myScanner.close();
    }
}

class ArrayReduce{
    //删除数组中指定索引的元素
    public static void main(String[] args){
        int[] arr = new int[]{1,2,3};
        Scanner myScanner = new Scanner(System.in);

        while(true) {
            System.out.println("=====是否在数组种删除元素（y/n）=======");
            if (!myScanner.hasNext("y") && !myScanner.hasNext("n")) {
                myScanner.next();
                System.out.println("输入错误，请重新输入(y/n)");
                continue;
            }//判断下一个输入的是否是y/n
            char chance = myScanner.next().charAt(0);//接收是否要删除的字符
            if(chance == 'n'){
                break;
            }//如果不继续添加，那么退出
            if(arr.length == 1){
                System.out.println("数组只剩下一个元素，无法删除");
                break;
            }
            System.out.println("请输入要删除第几个数字");
            int index = myScanner.nextInt();//接收要删除的数字的索引 Index - 1
            if(index < 1 || index > arr.length){
                System.out.println("输入的索引超出了数组的范围,请重新输入");
                continue;
            }
            int[] arrRed = new int[arr.length - 1];//定义新数组长度是旧数组的长度减1

            for (int i = 0; i < index - 1; i++) {
                arrRed[i] = arr[i];
            }
            for (int i = index; i < arr.length; i++) {
                arrRed[i-1] = arr[i];
            }
            arr = arrRed;//将新的数组的地址给原来的数组，旧数组丢弃
            System.out.println("======缩减后的数组为=======");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + "\t");
            }
            System.out.println();
        }
        myScanner.close();

    }
}

class BubbleSort{
    //演示冒泡排序（编程思路很重要）
    //第一次遍历将最大的数字放在最后面
    //第二次遍历将第二大的数字放在倒数第二个位置，并且需要遍历的次数减1
    //第三次遍历将第三大的数字放在倒数第三个位置，并且需要遍历的次数减1
    //直到遍历（数组长度 - 1）这么多次，即可排列好数组
    public static void main(String[] args){
    int[] arr = new int[]{13,21,79,11,144};

    int temp = 0;
    for(int j = arr.length - 1; j > 0;j--) {
        int count = 0;//记录交换的次数，如果一次遍历一次都没有交换，那么说明数组已经有序了
        for (int i = 0; i < j; i++) {
            if (arr[i] > arr[i + 1]) {
                temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
                count++;
            }
        }
        if(count == 0){
            System.out.println("数组已经有序");
            break;
        }//如果数组提前有序，那么直接退出
        System.out.println("第" + (arr.length - j) + "次遍历后的数组为:");
        for(int i = 0;i < arr.length;i++){
            System.out.print(arr[i] + "\t");
        }
        System.out.println();//打印每次遍历后的数组
    }//冒泡排序，每一轮将最大的数字冒泡到数组的末尾
    System.out.println("从小到大排序后的数组为:");
    for(int i = 0;i < arr.length;i++){
        System.out.print(arr[i] + "\t");
    }//输出排序后的数组

    }
}

class SeqSearch{
    //演示顺序查找（编程思路很重要），特别是定义一个变量来记录要查找的元素的索引，从而判断是否找到了
    public static void main(String[] args){
        String[] names = {"白眉鹰王","金毛狮王","紫衫龙王","青翼蝠王"};
        Scanner myScanner = new Scanner(System.in);
        while(true) {
            System.out.println("请输入要查找的英雄名称（输入q退出）：");
            String name = myScanner.next();
            if (name.equals("q")) {
                break;
            }//输入q退出
            int index = -1;//这个编程思想很重要，这个变量记录要查找的元素的索引，如果找不到，则返回-1
            for (int i = 0; i < names.length; i++) {
                if (name.equals(names[i])){
                    System.out.println("恭喜你，找到了" + name + "，索引为:" + i);
                    index = i;//记录要查找的元素的索引
                    break;
                }
            }//遍历寻找一边是否有该元素
            if (index == -1) {
                System.out.println("sorry~，没有找到该英雄");
                continue;
            }
        }
    }
}

class TwoDimensionalArray01{
    //演示二维数组,二维数组快速入门
    public static void main(String[] args){
        int[][] arr = new int[][]{{1,2,3,0,0,0},{4,0,5,0,0,6},{7,8,9,0,0,0}};
        /*
        1 2 3 0 0 0
        4 0 5 0 0 6
        7 8 9 0 0 0
        arr.length表示二维数组中有多少个元素，也就是二维数组中有多少个一维数组，也就是二维数组的行数
        arr[i].length表示二维数组中第i+1个一维数组的长度，也就是第i+1行有多少个元素 因为是从0开始，所以是i+1
         */
        for(int i = 0;i < arr.length;i++){
            for(int j = 0;j < arr[i].length;j++){
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();
        }
    }
}

class TwoDimensionalArray02{
    /*
    1.二维数组的动态初始化
    重点：二维数组在内存中的存在形式是先在栈中创建一个地址指向堆中空间，堆中空间中存储的是每个一维数组的地址
    然后每一个一维数组的地址指向堆中的一个一维数组，堆中的每个一维数组存储的是元素的值
    2.二维数组的动态初始化第二种
    先声明，在开辟空间
    int[][] arr;
    arr = new int[2][3];
    3.二维数组的动态初始化，列数不确定
    实际上就是二维数组中的每一个一维数组他们的元素个数可以是不一样的，所以列数可以不确定
    int[][] arr = new [3][];//初始化一个3行的二维数组，但每行的列数不确定
    for(int i = 0; i < arr.length; i++){//遍历每一个arr数组
        arr[i] = new int[i+1];//为每一个一维数组开辟空间
        //如果没有重新给一维数组开辟空间，那么arr[i]就是null
        //遍历一遍数组，给每一个元素赋值
        for(int j = 0;j < arr[i].length;j++){
        arr[i][j] = i + 1;//赋值
        }
        System.out.println("=====arr的数据=====");
    for(int i = 0; i < arr.length;i++){//遍历每一行打印arr的数据
        for(int j = 0; j < arr[i].length;j++){//打印每一个一维数组的数据
            System.out.print(arr[i][j] + " ");
        }
        System.out.println();
    }
    }
    4.二维数组的静态初始化
    int[][] arr = new int[][]{{1,2,3},{4,5,6}};
     */
    public static void main(String[] args){
        int[][] arr = new int[3][4];//初始化一个3行4列的二维数组
        for(int i = 0;i < arr.length;i++){//遍历有多少个一维数组
            for(int j = 0;j < arr[i].length;j++){//遍历每个单独的一维数组
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();//换行
        }
    }

}

class TwoDimensionalArray03{
    //遍历一个数组，并求出他的和
    public static void main(String[] args){
    int[][] arr = new int[][]{{4,6},{1,4,5,7},{-2}};

    int sum = 0;
    for(int i = 0; i < arr.length; i++){
        for(int j = 0;j < arr[i].length;j++){
            sum += arr[i][j];
        }
    }
    System.out.println("数组元素的和为:" + sum);
    }
}