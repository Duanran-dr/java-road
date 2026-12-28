package com.dr.extend_.exercise;

public class ExtendsExercise03 {
    public static void main(String[] args) {
        PC pc = new PC("Intel", 16, 512, "Dell");
        pc.printInfo();//cpu:Intel memory:16 disk:512 brand:Dell
        NotePad notePad = new NotePad("Intel", 16, 512, "白色");
        notePad.printInfo();//cpu:Intel memory:16 disk:512 color:白色
    }
}
/*
编写Computer类，包含CPU、内存、硬盘等属性，getDetails方法用于返回Computer的详细信息
编写PC子类，继承Computer类，添加特有属性[品牌brand】
编写NotePad子类，继承Computer类，添加特有属性[color】
编写Test类，在main方法中创建PC和NotePad对象，分别给对象中特有的属性赋值，以及从Computer类继承的属性赋值，并使用方法并打印输出信息。
 */