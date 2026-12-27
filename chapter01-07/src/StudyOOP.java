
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

        //验证一下克隆对一个新的person是否成功了
        Person p2 = obj.copyPerson(p);
        System.out.println("p2的年龄是：" + p2.age + ", 姓名是：" + p2.name);//应该输出20000和jack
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
    //演示克隆一个对象
    /*
    编写一个方法copyPerson，可以复制一个Person对象，返回复制的对象。
    注意要求得到新对象和原来的对象是两个独立的对象，只是他们的属性相同
    编写方法的思路：
    1.方法的返回类型：person
    2.方法的对象名字：copyPerson
    3.方法的形参：(Person p)
    4.方法体：创建一个新对象，并复制属性，返回即可
     */
    public Person copyPerson(Person p){
        Person p2 = new Person();
        p2.name = p.name;
        p2.age = p.age;
        return p2;
    }
    //演示递归的实现
    //递归打印
    public void test300(int n){
        if(n > 2){
            test300(n - 1);//递归开始
        }
        System.out.println("n = " + n);
    }
    //演示递归实现阶乘
    public int factorial(int n){
        if(n == 1){
            return 1;
        }else {
            return n * factorial(n - 1);
        }
    }
    //演示递归实现斐波那契数列
    public int fibonacci(int n) {
        if (n >= 1) {
            if (n == 1 || n == 2) {
                return 1;
            } else {
                return fibonacci(n - 1) + fibonacci(n - 2);
            }
        }else{
            System.out.println("请输入n >= 1的数！");
            return -1;
        }
    }

    public int MonkeyEatProblem(int day) {
        /*
        猴子一天吃一半的桃子加一个，第十天还没吃发现只有1个了，求在第十天之前有多少个桃子？
        第十天：1个
        第九天：(第十天+1)*2=4
        第八天：(第九天+1)*2=10
        第七天：(第八天+1)*2=22
         */
        if(day == 10){//到第10天时MonkeyEatProblem(10)=1，递归结束
            return 1;
        }else if(day >= 1 && day <=10){
            return (MonkeyEatProblem(day + 1) + 1) * 2;//前一天的桃子等于后一天的桃子+1再总体乘2
        }else{
            System.out.println("请输入1-10的天数！");
            return -1;
        }
    }
}

class Recursion01{
    //演示递归的使用及原理
    /*
    递归的重要规则：
    1.执行一个方法时，就创建一个新的受保护的独立空间(栈空间)
    2.方法的局部变量是独立的，不会相互影响，比如n变量
    3.如果方法中使用的是引用类型变量(比如数组，对象)，就会共享该引用类型的数据
    4.递归必须向退出递归的条件逼近，否则就是无限递归,出现StackOverflowError, 死龟了:)
    5.当一个方法执行完毕，或者遇到return，就会返回，遵守谁调用，就
      将结果返回给谁，同时当方法执行完毕或者返回时，该方法也就执行完毕。
     */
    public static void main(String[] args) {
        AAA t = new AAA();
        //递归打印
        t.test300(4);//应该输出2,3,4
        //递归实现阶乘
        int res = t.factorial(5);
        System.out.println("5的阶乘是：" + res);
    }
}

class Recursion02{
    //调用方法，计算出第n个斐波那契数的值
    public static void main(String[] args) {
        AAA t = new AAA();
        int n = 7;
        int res = t.fibonacci(n);//调用斐波那契计算的方法
        if(res != -1)
            System.out.println("第" + n + "个斐波那契数是：" + res);//输出结果

        //猴子吃桃问题
        int day = 5;
        int peach = t.MonkeyEatProblem(day);
        if(peach != -1)
            System.out.println("猴子吃桃问题，第" + day + "天有：" + peach + "个桃子");
        }
    }

class Overload {
    //重载的定义:关键区别在于形参列表，其他的比如说返回类型，和形参变量名改变都是不算方法重载
    /*
    同一个类中，多个同名方法是允许存在的，但是形参列表必须不一样
    举个例子:System.out.println()中，方法println()的形参列表中可以实int double string等等
    1.形参个数不一样
    2.形参类型不一样
    3.形参顺序不一样
     */
    public static void main(String[] args) {
        int result = calculate(1, 2);
        System.out.println("Result: " + result);
        int result2 = calculate(1, 2, 3);
        System.out.println("Result: " + result2);
        double result3 = calculate(1.5, 2.5);
        System.out.println("Result: " + result3);
    }

    //构建同名方法
    public static int calculate(int a, int b) {
        return a + b;
    }
    public static int calculate(int a, int b, int c) {
        return a + b + c;
    }
    public static double calculate(double a, double b) {
        return a + b;
    }
    public static double calculate(int a, double b) {
        return a + b;
    }
    public static double calculate(double a, int b) {
        return a + b;
    }

}

class VarParameter{
    //演示可变参数的使用
    public static void main(String[] args){
    Drmethod d = new Drmethod();
    int res = d.sum(1,5,16);
    System.out.println("可变参数的和是: " + res);
    }
}

class Drmethod{
    //实现两个数的和，3个数的和，4个数的和...
    //可以使用方法重载
    /*
    public int sum(int n1,int n2){//两个数的和
        return n1 + n2;
    }
    public int sum(int n1,int n2,int n3){//三个数的和
        return n1 + n2 + n3;
    }
    public int sum(int n1,int n2,int n3,int n4){//四个数的和
        return n1 + n2 + n3 + n4;
    }
    */
    //上面的方法名称相同，功能相同，参数个数不相同 --> 可以使用可变参数优化
    //可以使用可变参数
    //1.int... 表示接收的是可变参数，类型是int，即可以接收多个int(0-多个)
    //2.使用可变参数时，可以当作数组来使用，即 nums 可以当成一个数组
    //3.当作数组使用的话直接遍历求和就行
    public int sum(int... nums){
        int res = 0;
        for(int i = 0; i < nums.length; i++){
            res += nums[i];
        }
        System.out.println("接收的参数个数是: " + nums.length);
        return res;
    }

    public void f1(int[]... arr){//似乎是可以传进去二维数组的，
        System.out.println("一维数组的长度是: " + arr.length);
        System.out.println("一维数组中元素的个数是: " + arr[0].length);//打印第一个一维数组里元素的个数
    }

    public String showScore(String names,double... scores){
        double totalScore = 0;
        for(int i = 0; i < scores.length; i++){
            totalScore += scores[i];
        }
        return names + "的" + scores.length + "科总分是:" + totalScore;
    }

}

class VarParameterDetails{
    //细节1：可变参数的形参可以是0个或者任意多个
    //细节2：可变参数的实参可以是数组
    //细节3：可变参数的本质就是数组
    //细节4：可变类型的参数可以和普通类型的参数一起放在形参列表中，但是可变参数要在最后
    //细节5：一个形参列表中只能出现一个可变类型的参数
    public static void main(String[] args) {
        int[] arr = new int[]{1,3,6};
        int[][] arr2 = new int[][]{{2,4,5,4},{4,9}};
        Drmethod d = new Drmethod();
        d.f1(arr);//传进去一个一维数组
        //如果是d.f1();这样调用，会报错，因为f1方法的形参是int[]... arr，至少需要传一个int[]数组
        d.f1(arr2);//传进去一个二维数组
    }
}

class VarParameterExercise{
    public static void main(String[] args) {
        Drmethod d = new Drmethod();
        //d.showScore("milan",84,95,73);
        System.out.println(d.showScore("milan",84,95,73));
    }
}

class VarScopeDetails{
    //作用域细节需要背下来
    /*
    作用域中包括有全局变量和局部变量，全局变量一般指属性，局部变量一般指成员方法中创建的变量
    作用域的注意事项和细节：
    1.属性和局部变量可以重名，访问时遵循就近原则
    2.在同一个作用域中，比如在同一个成员方法中，两个局部变量，不能重名。
    3.属性生命周期较长，伴随着对象的创建而创建，伴随着对象的死亡而死亡。
      局部变量，生命周期较短，伴随着它的代码块的执行而创建，伴随着代码块的结束而死亡。即在一次方法调用过程中。
    4.作用域范围不同：全局变量/属性:可以被本类使用，或其他类使用(通过对象调用)
                    局部变量:只能在本类中对应的方法中使用
    5.修饰符不同：全局变量/属性可以加修饰符；局部变量不可以加修饰符
     */
    public static void main(String[] args) {

    }
}

class Constructor01{
    //编写一个main方法，用于测试C类中的构造方法
    //构造器的作用：用于创建对象的同时，初始化对象的属性
    public static void main(String[] args){
        //当我们new一个新的对象的时候，通过构造器指定名字和年龄
        C c = new C("milan",18);//创建一个新的C类并直接赋予属性的值
        System.out.println("C的信息如下：");
        System.out.println("C的名字是：" + c.name + " " + "C的年龄是：" + c.age);
    }
}

class ConstructorDetails{
    /*
    构造器的细节：
    1.一个类可以定义多个不同的构造器，即构造器的重载
    2.构造器名字必须和类名完全相同
    3.构造器没有返回类型，甚至没有void
    4.构造器是完成对象的初始化，不是创建对象
    5.在创建对象的时候，系统自动调用该类的构造方法，完成对象的初始化
    6.如果程序员没有定义构造器，系统会自动给类生成一个默认无参构造器(也叫默认构造器)，可以通过javap反编译查看
        默认构造器
        class Dog{

        }
      如果是C c = new C();这个()表示调用的是默认构造器
      //一旦定义了自己的构造器，默认构造器就被覆盖了，就不能再使用默认的无参构造器
      //除非显式地定义一个无参构造器，即C(){}这样(这点很重要)
     */
    public static void main(String[] args){
        C c = new C("jack",40);//第一个构造器
        C c1 = new C("milan");//第二个构造器
        System.out.println("C的信息如下：");
        System.out.println("C的名字是：" + c.name + " " + "C的年龄是：" + c.age);
        System.out.println("C1的信息如下：");
        System.out.println("C1的名字是：" + c1.name + " " + "C1的年龄是：" + c1.age);
    }
}

class ConstructorExercise {
    public static void main(String[] args) {
        //调用默认构造器和带参构造器分别使用
        C c1 = new C();//调用默认构造器
        C c2 = new C("jack", 20);
        //c1.age = 10;这里注意可以直接在默认构造器中直接赋值
        System.out.println("C1的姓名是：" + c1.name + " " + "C1的年龄是：" + c1.age);//输出C1的姓名和年龄
        System.out.println("C2的姓名是：" + c2.name + " " + "C2的年龄是：" + c2.age);//输出C2的姓名和年龄
    }
}
//在创建C对象的时候，就直接指定这个对象的年龄和姓名
class C{
    String name;
    int age;
    //构造器
    /*
    1.构造器的名称必须和类名完全相同
    2.构造器没有返回类型，甚至没有void
    3.(String cname,int cage)是构造器的形参列表，和成员方法一样
     */
    //第一个构造器
    public C(String cname,int cage){
        System.out.println("构造器被调用~~完成对象属性初始化");
        name = cname;
        age = cage;
    }
    //第二个构造器
    public C(String cname){//构造器重载，构造器本质上是一个方法，所以当然可以重载
        System.out.println("构造器被调用~~完成对象属性初始化");
        name = cname;
    }
    //显式定义一下默认构造器
    public C(){
        age = 18;//构造器本质上就是为了初始化对象的属性的一个方法，所以这里就能理解为什么可以这样做了
    }
}

class ThisDetail{
    //编写一个main方法
    /*
    1.this关键字可以用来访问本类的属性(this.属性名)、方法、构造器
    2.this用于区分当前类的属性和局部变量,this明确访问类中的属性
    3.访问成员方法的语法:this.方法名(参数列表);
    4.访问构造器语法:this(参数列表);注意只能在构造器中使用(即只能在构造器中去访问另外一个构造器,必须放在第一个语句)
    5.this不能在类定义的外部使用，只能在类定义的方法中使用。
     */
    public static void main(String[] args) {
        T1 t = new T1();
        t.f2();
        t.f3();
    }
}

class T1{
    String name = "milan";
    int age = 18;
    /*
    访问构造器语法:this(参数列表);
    注意只能在构造器中使用(即只能在构造器中去访问另外一个构造器)
    注意：访问构造器的语法：this(参数列表);必须放置在第一条语句
     */
    public T1(){
        //这里去访问T1(String name,int age)
        this("jack",10);
        System.out.println("无参构造器被调用");
    }
    public T1(String name,int age){
        System.out.println("T1(String name,int age)构造器被调用");
    }
    //细节：this访问成员方法，this.方法名()
    public void f1(){
        System.out.println("f1方法被调用");
    }
    public void f2(){
        //调用本类的f1
        System.out.println("f2方法被调用");
        //第一种
        f1();//
        //第二种
        this.f1();
    }
    public void f3(){
        String name = "Smith";
        System.out.println("name=" + name + " age" + age);//通过就近原则访问
        System.out.println("name=" + this.name + " age" + this.age);//this明确访问属性
    }

}

class ThisExercise{
    //this的用法，比较两个人是否相等
    //谁调用this就指哪个对象的属性
    //本质上是调用对象的属性与该对象中的比较方法中传入的新对象的属性进行比较
    public static void main(String[] args) {
        Person1 p1 = new Person1("jack",18);
        Person1 p2 = new Person1("milan",18);
        System.out.println(p1.compareTo(p2));
    }
}

class Person1{
    /*
    定义Person类，里面有name、age属性，并提供compareTo比较方法，用于判断是否和另一个人相等，
    提供测试类TestPerson用于测试，名字和年龄完全一样，就返回true，否则返回false
     */
    String name;
    int age;
    public Person1(String name,int age){//用构造器来初始化属性
        this.name = name;
        this.age = age;
    }
    //compareTo比较方法
    public boolean compareTo(Person1 p){
        //名字和年龄完全一样
        return this.name.equals(p.name) && this.age == p.age;
    }
}


