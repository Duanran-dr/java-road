public class Test {
    public static void main(String[] args) {

        System.out.println("书名\t作者\t价格\t销量\n三国\t罗贯中\t120\t1000");
    }
}

class charname {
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
        System.out.println(c2);//c2是一个字符，所以会去找c2的ASCII码
    }
}