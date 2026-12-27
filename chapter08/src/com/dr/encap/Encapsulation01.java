package com.dr.encap;

public class Encapsulation01 {
    /*
    不能随便查看人的年龄，工资等隐私，并对设置的年龄进行合理的验证。
    年龄合理就设置，否则给默认年龄，必须在 1-120，年龄，
    工资不能直接查看 name的长度在 2-6 字符之间
     */
    public static void main(String[] args) {
        Person person = new Person();//创建一个新对象
        person.setName("jack");
        person.setAge(20);
        person.setSalary(30000);

        person.info();//调用打印方法
        System.out.println("=======smith的信息为===========");
        Person smith = new Person("smith", 2000, 50000);//创建一个新对象
        smith.info();

    }
}
class Person {
    public String name;//名字公有化
    private int age;//年龄私有化
    private double salary;//薪水私有化

    public Person() {
    }

    public Person(String name, int age, double salary) {
//        this.name = name;
//        this.age = age;
//        this.salary = salary;
        //将set方法写在构造器中，这样仍然可以验证
        this.setName(name);
        this.setAge(age);
        this.setSalary(salary);
    }

    //自己写setXxx 和 getXxx 太慢，我们使用快捷
    //然后根据要求来完善我们的代码。
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name.length() >= 2 && name.length() <= 6) {
            this.name = name;
        }else{
            this.name = "jack";
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age >= 1 && age <=120) {//满足条件赋值
            this.age = age;
        }else{
            System.out.println("你输入的年龄不对(1-120)，给默认年龄18岁");
            this.age = 18;//年龄不合理给一个默认值
        }
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
    public void info(){
        System.out.println("name = " + name + ", age = " + age + ", salary = " + salary);
    }
}