package com.dr.poly.polyparameter;

public class PolyParameter {
    //多态的应用：多态参数
    //方法定义的形参类型为父类类型，实参类型允许为子类类型
    public static void main(String[] args) {
        PolyParameter polyParameter = new PolyParameter();//创建主方法的对象
        Worker worker = new Worker("jack",2500);//创建一个woker对象
        Manager manager = new Manager("milan",5000,200000);//创建一个manager对象
        polyParameter.showEmpAnnual(worker);//将worker对象传递给showEmpAnnual方法
        polyParameter.showEmpAnnual(manager);//将manager对象传递给showEmpAnnual方法

        //调用一下管理办法
        polyParameter.testWork(worker);
        polyParameter.testWork(manager);

    }
    //添加一个展示年薪的方法
    public void showEmpAnnual(Employee e) {//动态绑定机制
        System.out.println(e.getName() + "的年薪为" + e.getAnnual());
    }
    //添加一个管理办法，如果是worker则调用work方法，如果是manager，则调用manage方法
    public void testWork(Employee e) {
        if(e instanceof Worker){
            ((Worker)e).work();//向下转型操作
        } else if (e instanceof Manager) {
            ((Manager)e).manage();
        }else {
            System.out.println("out");
        }
    }
}
