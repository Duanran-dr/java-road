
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