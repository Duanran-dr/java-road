import java.util.Scanner;

public class HomeworkOOP {
    public static void main(String[] args) {
        //测试A01
        A01 a01 = new A01();
        double[] arr = {1,2.2,36,47.5,55.2};//null;//{}
        Double max = a01.max(arr);
        if(max != null){//用包装类接收，看是否右null值，因为double不能接收null值
            System.out.println("arr数组的最大值为：" + max);
        }else{
            System.out.println("arr数组输入有误");
        }

        //测试A02
        String[] str = {};//new String[]{"jack","milan","smith"};//null;//{}要防止数组为空的情况
        A02 a02 = new A02();
        Integer index = a02.find(str,"milan");
        if(index == null) {//if判断语句的顺序也有讲究，把要出错的放在前面，这样的话，如果index为null，
                           //下面的index == -1就不会判断了,直接避免了Integer的自动拆箱问题
                            //或者不拆箱else if (Integer.valueOf(-1).equals(index))
            System.out.println("str数组输入有误");
        }else if(index == -1){
            System.out.println("milan不在str数组中");
        }else{
            System.out.println("milan在str数组中的索引为：" + index);
        }

        //测试A03
        A03 a03 = new A03();
        int[] arr2 = a03.copyArr(new int[]{1,2,3,4,5});
        //打印arr2验证
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
        System.out.println();

        //利用book类更新图书的价格
        Book book = new Book(120);
        book.info();
        double upPrice = book.updatePrice();
        book.info();

        //构建两个Cale计算类的对象测试Cale类
        Cale c1 = new Cale(1,0);
        Cale c2 = new Cale(5,1.2);
        System.out.println("c1中" + c1.add());
        System.out.println("c1中" + c1.sub());
        System.out.println("c1中" + c1.mul());
        System.out.println("c1中" + c1.div());
        System.out.println("=========================");
        System.out.println("c2中" + c2.add());
        System.out.println("c2中" + c2.sub());
        System.out.println("c2中" + c2.mul());
        System.out.println("c2中" + c2.div());

        //测试Dog类的show()方法
        Dog d = new Dog("小白",5,"白色");
        d.show();//调用show()方法

        //测试Music类的play()和getinfo()方法
        Music m = new Music("小幸运",3.5);
        m.play();
        m.getinfo();

        //将对象作为参数传递给方法
        Circle c = new Circle(5);
        PassObject p = new PassObject();
        p.printAreas(c, 11);
        System.out.println("当前半径为：" + c.radius);

        //测试猜拳游戏
        Rock_paper_scissors_game r = new Rock_paper_scissors_game();//创建一个猜拳游戏对象
        Scanner myScanner = new Scanner(System.in);//创建一个Scanner对象接收输入
        while(true) {
            System.out.println("请输入你的选择：0代表石头，1代表剪刀，2代表布");
            if(!myScanner.hasNextInt()){
                System.out.println("输入错误,请重新输入");
                myScanner.next();//清空缓冲区，很重要，这一次忘记写了
                continue;
            }//排除非数字输入
            int choice = myScanner.nextInt();//先判断是不是数字，再接收用户输入，不然要抛异常
            if(choice != 0 && choice != 1 && choice != 2 && choice != 3){
                System.out.println("输入错误,请重新输入0、1、2");
                continue;
            }//排除非0，1，2输入
            if(choice == 3){
                System.out.println("已退出猜拳游戏");
                break;
            }

            r.guess(choice);//调用guess方法判定猜拳是否胜利
        }
    }
}

class A01{
    //编写类A01，定义方法max，实现求某个double数组的最大值，并返回
    public Double max(double[] arr){//本来是返回double值，这里用Double包装类接收返回的null值
        //考虑代码的健壮性,自己做的时候没想到这一点
        //先判断arr不等于null，再判断数组长度大于0
        if(arr != null && arr.length > 0) {
            double max = arr[0];
            for (int i = 1; i < arr.length; i++) {//遍历数组
                if (arr[i] > max) {
                    max = arr[i];
                }
            }
            return max;//double
        }else{
            return null;
        }
    }
}

class A02{
    //编写类A02，定义方法find，实现求某个字符串在字符串数组中的位置，并返回，如果不存在返回-1
    public Integer find(String[] arr, String str){
        int index = -1;
        //遍历数组，如果找到就返回索引
        if(arr != null && arr.length > 0) {
            for (int i = 0; i < arr.length; i++) {
                if (str.equals(arr[i])) {
                    index = i;
                }
            }
            //没有找到就返回-1
            return index;
        }else {
            return null;
        }
    }
}

class Book{
    double price;
    public Book(double price){
        this.price = price;
    }//构造器
    public double updatePrice(){
        if(this.price > 150){
            this.price = 150;
        }else if(this.price > 100){
            this.price = 100;
        }
        return this.price;
    }
    public void info(){
        System.out.println("图书的价格为：" + this.price);
    }
}

class A03{
    //编写类A03，实现数组的复制功能copyArr，输入旧数组，返回一个新数组，元素和旧数组相同
    public int[] copyArr(int[] arr){
        int[] arr1 = new int[arr.length];
        for(int i = 0; i < arr.length; i++){
            arr1[i] = arr[i];
        }
        return arr1;
    }
}

class Circle{
    double radius;
    public Circle(){

    }//添加一个无参构造器
    //创建一个构造器，用于初始化半径
    public Circle(double radius){
        this.radius = radius;
    }
    public double getC(){
        return 2 * Math.PI * radius;
    }//得到圆的周长
    public double findArea(){
        return 3.14 * radius * radius;
    }//得到圆的面积
    public void setRadius(double radius){
        this.radius = radius;
    }//写一个方法来改变半径
}

class Cale{
    /*
    6.编程创建一个Cale计算类，在其中定义2个变量表示两个操作数，
      定义四个方法实现求和、差、乘、商(要求除数为0的话，要提示)并创建两个对象，分别测试
     */
    double n1;
    double n2;
    //添加一个构造器直接定义属性
    public Cale(double n1, double n2){
        this.n1 = n1;
        this.n2 = n2;
    }//添加一个无参构造器
    public Cale(){
    }
    public String add(){
        return "两个数的和为：" + (n1 + n2);
    }
    public String sub(){
        return "两个数的差为：" + (n1 - n2);
    }
    public String mul(){
        return "两个数的积为：" + (n1 * n2);
    }
    public String div(){
        if(n2 == 0){
            return "除数不能为0";
        }else {
            return "两个数的商为：" + (n1 / n2);
        }
    }
}

class Dog{
    String name;
    int age;
    String color;
    //添加一个构造器直接定义属性
    public Dog(String name, int age, String color){
        this.name = name;
        this.age = age;
        this.color = color;
    }
    public void show(){
        System.out.println("狗的名字是：" + name + ",年龄是：" + age + ",颜色是：" + color);
    }
}

class Music{
    /*
    定义Music类，里面有音乐名name、音乐时长times属性，并有播放play功能和返回本身属性信息的功能方法
     */
    String name;
    double times;
    //创建一个构造器
    public Music(String name, double times){
        this.name = name;
        this.times = times;
    }
    public void play(){
        System.out.println("正在播放：" + name + ",时长为：" + times);
    }
    public void getinfo(){
        System.out.println("音乐名字是：" + this.name + ",时长为：" + this.times);
    }
}

class Methodtest{
    /*
    在测试方法中，调用method方法，代码如下，编译正确，试写出method方法的定义形式
    调用语句为:System.out.println(method(method(10.0,20.0),100);
     */
    public double method(double n1,double n2){
        return 0;
    }
}

class Employee{
    /*
    创建一个Employee类，属性有(名字，性别，年龄，职位，薪水)，提供3个构造方法，可以初始化
    (1)(名字，性别，年龄，职位，薪水),(2)(名字，性别，年龄)
    (3)职位，薪水)，要求充分复用构造器
     */
    String name;
    int age;
    String sex;
    String job;
    double salary;
    //添加一个构造器直接定义属性
    public Employee(String name, int age, String sex, String job, double salary){
        this(name, age, sex);//调用构造器，复用构造器
        this.job = job;
        this.salary = salary;
    }//
    public Employee(String name, int age, String sex){
        this.name = name;
        this.age = age;
        this.sex = sex;
    }
    public Employee(String job,double salary){
        this.job = job;
        this.salary = salary;
    }
}

class PassObject{
    /*
    将对象作为参数传递给方法
    题目要求:
    (1)定义一个Circle类，包含一个double型的radius属性代表圆的半径，——findArea()方法返回圆的面积。
    (2)定义一个类PassObject，在类中定义一一个方法printAreas ()，该方法的定义如下:
    (2)定义一个类PassObject，在类中定义一一个方法printAreas ()，该方法的定义如下:
       public void printAreas(Circle c, int times)
       times为5，则输出半径1、2、3、4、5，以及对应的圆面积。
    (2)定义一个类PassObject，在类中定义一一个方法printAreas ()，该方法的定义如下:
       public void printAreas(Circle c, int times)
    (3)在printAreas方法中打印输出1到times之间的每个整数半径值，以及对应的面积
    (4)在主方法中调用printAreas()方法，调用完毕后输出当前半径值。程序运行结果如图所示
     */
    public void printAreas(Circle c, int times){
        System.out.println("Radius" + "\t\tArea");
        for(int i = 1; i <= times; i++){
            //c.radius = i;//不用这个，去重新写个一个set方法设置半径
            c.setRadius(i);//这是一个很重要的思想，每一步有每一步的方法，不要乱
            System.out.println(c.radius + "\t\t\t" + c.findArea());//这里的c.radius改成(double)i更好,
            // 因为这里的radius是public，如果是private的话好像是不能在类外调用类的属性的
        }
    }
}

class Rock_paper_scissors_game {
    //写一个石头剪刀布的游戏，要求用户输入0、1、2，分别代表石头、剪刀、布，然后判断用户是否胜利
    //0代表石头，1代表剪刀，2代表布
    int counter = 0;//初始化赢得次数
    int counterCom = 0;//初始化输的次数
    public void guess(int n1){
        int computer = (int) (Math.random() * 3);//生成0-2的随机数
            if (n1 == computer) {
                System.out.println("平局");
            } else if (n1 == 0 && computer == 2) {//石头对布
                System.out.println("你输了");
                counterCom++;
            } else if (n1 == 1 && computer == 0) {//剪刀对石头
                System.out.println("你输了");
                counterCom++;
            } else if (n1 == 2 && computer == 1) {//布对剪刀
                System.out.println("你输了");
                counterCom++;
            } else if (n1 == 2 && computer == 0) {//布对石头
                System.out.println("你赢了");
                counter++;
            } else if (n1 == 1 && computer == 2) {//剪刀对布
                System.out.println("你赢了");
                counter++;
            } else if (n1 == 0 && computer == 1) {//石头对剪刀
                System.out.println("你赢了");
                counter++;
            }
            System.out.println("目前战绩" + counter + ":" + counterCom);
    }
}