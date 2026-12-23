
public class StudyOOP {
    //利用面向对象的方法来解决需求
    //输出每只猫的信息，包括姓名，年龄，颜色
    /*
    //单独变量来解决=>不利于数据的管理(你把一只猫的信息拆解)
    /第1只猫信息
    String cat1Name ="小白";
    int cat1Age = 3;
    String cat1color ="白色";
    //第2只猫信息
    String cat2Name = "小花";
    int cat2Age = 100;
    String cat2Color = "花色";
    //数组 ===>(1)数据类型体现不出来(2)只能通过[下标]获取信息，造成变量名字和内容
    的对应关系不明确(3)不能体现猫的行为
    //第1只猫信息
    String[] cat1 = {"小白","3","白色"};
    String[] cat2 = {"小花","100","花色"};
     */
    public static void main(String[] args) {
        //实例化一只猫
        Cat cat1 = new Cat();//new Cat()创建一只猫 Cat cat1将创建的猫赋给cat1
        //值得要注意的是只有new Cat()创建的猫才是新的对象,前面的Cat cat1只是创建了一个对象名指向了对象
        //可以理解为假如说有一个人叫小明，那么小明只是他的名字，而他这个人才是真正的对象，创建对象同理
        cat1.name = "小白";
        cat1.age = 3;
        cat1.color = "白色";

        //实例化第二只猫
        Cat cat2 = new Cat();
        cat2.name = "小花";
        cat2.age = 100;
        cat2.color = "花色";

        System.out.println("第一只猫的信息:\n" + "姓名：" + cat1.name + "\n年龄："
        + cat1.age + "\n颜色：" + cat1.color);
        System.out.println("第二只猫的信息:\n" + "姓名：" + cat2.name + "\n年龄："
        + cat2.age + "\n颜色：" + cat2.color);

        /*
        //方法使用
        //2.先创建对象，然后调用方法即可
        //1.方法写好后，如果不去调用(使用)，不会输出
         */
        System.out.println("====方法使用====：");
        Person p1 = new Person();
        p1.speak();//调用方法
        p1.cal01();//调用名为cal01的方法
        p1.cal02(1000);//调用名为cal02的方法，传递参数1000
        //调用getSum方法，同时num1=10，num2=20
        //把方法getSum的返回值赋给result
        int result = p1.getSum(10,20);
        System.out.println("10和20的和为：" + result);

        /*
        成员方法的定义：
        public 返回数据类型 方法名 (形参列表){
            //方法体
            语句;
            return 返回值;
        }
        1.参数列表:表示成员方法输入，cal(int n)
        2.数据类型(返回类型):表示成员方法输出，void表示没有返回值
        3.方法主体:表示为了实现某一功能代码块
        4.return 语句不是必须的。
         */
        Mytools myTools = new Mytools();//创建一个Mytools的实例
        int[][] arr = new int[][]{{1,2,3},{0,0,1},{1,0,1}};//定义一个实际的二维数组
        myTools.tool(arr);//调用myTools对象的tool来打印一个二维数组
    }
}


class Cat{
    //属性/成员变量：可以是基本数据类型，也可以是引用数据类型
    //属性的定义和变量相同：访问修饰符 数据类型 属性名；
    //访问修饰符：有四种，从大到小依次为：public protected 默认 private
    //对象的属性有默认值，和数组的规则一样，也就是说如果不给对象的属性赋值，也是有默认值的
    //int 0,short 0,byte 0,long 0, float 0.0,double 0.0,
    //char \u0000, boolean false，String null
    String name;//名字
    int age;//年龄
    String color;//颜色
    String[] master;//属性也可以是数组
    //行为
}

/*
以下为笔记：
=====如何创建对象======：
1.先声明再创建：
Cat cat1;
cat1 = new Cat();
2.直接创建
Cat cat1 = new Cat();
====如何访问属性======
对象名.属性名
eg:cat1.name;
=====类与对象的内存分配和传递（重要）======
首先是在方法区加载类的属性和方法，然后是在堆内存中开辟空间，最后是栈内存中创建对象名并指向堆内存中的对象
然后再对指定的属性进行赋值；
new Cat();//才是在内存中开辟空间，在没有new之前是不可以使用的，甚至没有值，不能指向任何对象
 */

class Person{
    String name;
    int age;
    String sex;
    /*
    //方法(成员方法)
    //添加speak 成员方法，输出“我是一个好人”
    //老韩解读
    //1.public 表示方法是公开
    //2.void:表示方法没有返回值
    //3.speak():speak是方法名，()形参列表
    //4.{}:方法体，可以写我们要执行的代码
    //5.System.out.println(”我是一个好人”);表示我们的方法就是输出一句话
     */
    public void speak(){
        System.out.println("我是一个好人");
    }
    //忝加cal01成员方法，可以计算从1+..+1000的结果
    public void cal01(){
        int sum = 0;
        for(int i = 1; i <= 1000; i++){
            sum += i;
        }
        System.out.println("1到1000的和为：" + sum);
    }
    //添加cal02成员方法，可以计算从1+..+n的结果
    //1.(int n)形参列表，表示当前有一个形参n，可以接收用户输入
    public void cal02(int n){
        int sum = 0;
        for(int i = 1; i <= n; i++){
            sum += i;
        }
        System.out.println("1到" + n + "的和为：" + sum);
    }
    //添加getSum成员方法，可以计算两个数的和
    //1.public表示方法是公开的
    //2.int表示方法返回一个int类型的数据
    //3.getSum 方法名
    //4.(int num1,int num2)形参列表，2个形参，可以接收用户传入的两个数
    //5.return：返回一个int类型的数据

    public int getSum(int num1,int num2){
        return num1 + num2;
    }

}

class Mytools{
    public void tool(int[][] map){//用于循环遍历打印一个数组
        System.out.println("====运用调用方法打印一个数组====");
        for(int i = 0; i < map.length; i++){
            for(int j = 0; j < map[i].length; j++){
                System.out.print(map[i][j] + " ");
            }
            System.out.println();
        }
    }

}

class MethodDetails{
    //1.一个方法最多有一个返回值 [思考，如何返回多个结果 返回数组]
    //eg:
    public int[] getSumAndSub(int n1,int n2){
        int[] resArr = new int[2];
        resArr[0] = n1 + n2;
        resArr[1] = n1 - n2;
        return resArr;
    }//返回多个值，通过数组

    //2.返回类型可以为任意类型，包含基本类型或引用类型(数组，对象)
    //看 getSumAndSub

    //3.如果方法要求有返回数据类型，则方法体中最后的执行语句必须为return 值;
    //而且要求返回值类型必须和return的值类型一致或兼容
    //eg:
    public double f1(){
        double n1 = 1.1 * 2.5;
        return n1;//必须要有返回的return，不然编译会报错
    }

    //4.如果方法是void，则方法体中可以没有return语句，或者只写return;
    //在实际工作中，我们的方法都是为了完成某个功能，所以方法名要有一定含义
    //最好是见名知意
    public void f2(){//方法命名要规范
        System.out.println("hello world");
        return;//可以省略不写
    }

    /*
    形参列表的细节：
    1.一个方法可以有0个参数，也可以有多个参数，中间用逗号隔开,比如 getSum(int n1,int n2)
    2.参数类型可以为任意类型，包含基本类型或引用类型，比如 printArr(int[][] map)
    3.调用带参数的方法时，一定对应着参数列表传入相同类型或兼容类型的参数! [getSum]
    4.方法定义时的参数称为形式参数，简称形参;方法调用时的传入参数称为实际参数，简称实参，
       实参和形参的类型要一致或兼容、个数、顺序也必须一致![演示]
    方法体注意细节：
    里面写完成功能的具体的语句，可以为输入、输出、变量、运算、分支、循环、方法调用，
    但里面不能再定义方法!即:方法不能嵌套定义。[演示]
     */

    /*
    方法调用细节：
    1.同一个类中的方法调用:直接调用即可。比如print(参数);
    2.跨类中的方法A类调用B类方法:需要通过对象名调用。比如 对象名.方法名(参数);
      也就是说需要在A类中先创建一个B类的对象，再通过对象名调用B类的方法。
     */

}

class MethodParameterPassingMechanism{
        //演示方法中基本数据类型的传参机制
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        AAA obj = new AAA();//创建AAA类的对象
        obj.swap(a, b);
        System.out.println("main中的a = " + a + ", b = " + b);

        //演示方法中引用数据类型的传参机制
        int[] arr = {1,2,3};
        obj.test100(arr);
        System.out.println("main中的数组元素：");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " \t");
        }
        System.out.println();//换行
        //如果是修改对象的属性，那么对象的属性也会改变，也是引用类型
        Person p = new Person();
        p.name = "jack";
        p.age = 10;//先给p一个值
        obj.test200(p);//test200方法中修改p的值，看一下会不会改变，因为对象也属于引用类型
        System.out.println("main中的p.age = " + p.age);//应该是=20000才对,
        //如果方法中p = null呢？不会改变main中的p.age，因为p只是对象的引用，改变的是引用，不是对象本身

    }
}


class AAA{
    //演示方法中基本数据类型的传参机制
    public void swap(int a,int b){
        System.out.println("交换前的数:\n" + "a = " + a + ", b = " + b);
        int tmp = a;
        a = b;
        b = tmp;//交换两个数
        System.out.println("交换后的数:\n" + "a = " + a + ", b = " + b);
    }
    //演示方法中引用数据类型的传参机制
    public void test100(int[] arr){
        arr[0] = 100;//修改元素
        System.out.println("test100的中数组的元素：");
        //遍历数组
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " \t");
        }
        System.out.println();
    }

    public void test200(Person p){
        //演示如果方法中的引用类型是对象会发生什么
        p.age = 20000;//修改对象属性
        //思考
        // 如果是p = null呢？
        //p = null;//如果是p = null 不会改变main中的p.age，因为p只是对象的引用，改变的是引用，不是对象本身
        //思考
        //如果是p = new Person(); 实际上还是不会改变对象的属性，因为已经重新创建了一个新的空间
        //p = new Person();
        //p.name = "Tom";
        //p.age = 20;
    }
}