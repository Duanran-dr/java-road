public class HanoiTower {
    public static void main(String[] args) {
        Tower tower = new Tower();
        tower.move(6, 'A', 'B', 'C');
    }
}

class Tower{
    public void move(int num, char a, char b, char c) {
        //num表示要移动的个数，a，b，c表示三个柱子
        if (num == 1) {
            System.out.println("Move disk " + num + " from " + a + " -> " + c);
            //只有一个盘子，那么直接移动到c柱子上
            return;
        }
        //逻辑很简单，将整体看成两个盘子进行移动得到的逻辑
        //如果想不明白可以带入num = 2来想
        //将整体看成两个盘子，那么最下面的就是一个盘子，剩下的n-1个盘子看成一个整体
        //(1)先移动上面的所有盘到b，借助c
        move(num - 1, a, c, b);//将n-1个盘子移动到b柱子上，然后将最下面的移动到c柱子上
        //(2)再把最下面的这个盘从a移动到c
        System.out.println("Move disk " + num + " from " + a + " -> " + c);
        //(3)再将b塔上的所有盘移动到c塔上，借助a
        move(num - 1, b, a, c);//将n-1个盘子从b柱子上移动到c柱子上
    }
}