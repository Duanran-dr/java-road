public class MiGongGame {
    /*
    小老鼠走迷宫游戏
    拓展思考：如何找出最短路径(1)穷举法 (2)图 -> 最短路径s
     */
    public static void main(String[] args) {
        //创建一个数组来表示地图，0表示墙，1表示可以通过的路，设置边界
       int[][] map = new int[8][7];
       //将数组四周都设置为1，表示地图迷宫的范围
        for(int i = 0; i < map[0].length; i++){//遍历列数找到每一行有多少格
            map[0][i] = 1;
            map[7][i] = 1;//将第一行和最后一行全部置1
        }
        for(int i = 0; i < map.length; i++){//遍历行数找到每一列有多少格
            map[i][0] = 1;
            map[i][6] = 1;//将第一列和最后一列全部置1
        }
        //接下来单独设置障碍物
        map[3][1] = 1;//第四行第二列设置为1，表示障碍物
        map[3][2] = 1;//第四行第三列设置为1，表示障碍物
        map[4][3] = 1;//第五行第四列设置为1，表示障碍物

        map[2][2] = 1;//测试回溯，设置这个障碍

        System.out.println("======当前地图的情况=======");
        for(int i = 0; i < map.length; i++){//打印当前地图
            for(int j = 0; j < map[i].length; j++){
                System.out.print(map[i][j] + " ");
            }
            System.out.println();
        }
        //使用findWay给老鼠找路
        T t = new T();
        t.findWay(map,1,1);//采用下右上左的找路方式

        System.out.println("======找到出路后的地图情况=======");
        for(int i = 0; i < map.length; i++){//打印当前地图
            for(int j = 0; j < map[i].length; j++){
                System.out.print(map[i][j] + " ");
            }
            System.out.println();
        }
    }
}

class T{
    //使用递归回溯的方法来解决老鼠出迷宫的问题
    //我的理解是用递归的方法来解决有点像从起点到终点可行就返回true，否则返回false，直接出结果
    //解读
    //1.findWay方法，用于寻找迷宫的路径
    //2.如果找到，就返回true，没有返回false
    //3.map为二维数组，表示地图
    //4.i，j就是老鼠的位置，初始化位置为(1,1)
    //5.因为使用递归的找路，所以先规定map数组各个值的含义
    //  0表示可以走，1表示障碍物，2表示可以走，3表示走过，但是走不通是死路
    //6.当map[6][5] == 2时，代表已经找到终点，就可以结束，否则还要继续找
    //7.先确定找路的策略：下->右->上->左，顺序固定
    public boolean findWay(int[][] map,int i,int j){

        if(map[6][5] == 2){//说明已经找到
            return true;
        }else {
            if (map[i][j] == 0) {//如果当前点是0，表示可以走
                map[i][j] = 2;//假定可以走通
                //使用找路策略，下->右->上->左
                if (findWay(map, i + 1, j)) {//下边
                    return true;
                } else if (findWay(map, i, j + 1)) {//右边
                    return true;
                } else if (findWay(map, i - 1, j)) {//上边
                    return true;
                } else if (findWay(map, i, j - 1)) {//左边
                    return true;
                } else {//说明该点走不通,
                    map[i][j] = 3;
                    return false;
                }
            }else {//如果当前点不是0，表示障碍物或者已经走过
                return false;
            }
        }
    }
public boolean findWay2(int[][] map,int i,int j){
        //改变找路的策略，看一下结果会有什么不同

        if(map[6][5] == 2){//说明已经找到
            return true;
        }else {
            if (map[i][j] == 0) {//如果当前点是0，表示可以走
                map[i][j] = 2;//假定可以走通
                //使用找路策略，上->右->下->左
                if (findWay2(map, i - 1, j)) {//上边
                    return true;
                } else if (findWay2(map, i, j + 1)) {//右边
                    return true;
                } else if (findWay2(map, i + 1, j)) {//下边
                    return true;
                } else if (findWay2(map, i, j - 1)) {//左边
                    return true;
                } else {//说明该点走不通,
                    map[i][j] = 3;
                    return false;
                }
            }else {//如果当前点不是0，表示障碍物或者已经走过
                return false;
            }
        }
    }
}