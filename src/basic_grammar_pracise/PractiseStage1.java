package basic_grammar_pracise;
//
//// 1. 这里只需要 import 一次，整个类都可以用
//import java.util.Scanner;
import java.util.Scanner;

public class PractiseStage1 {

    // 标准的入口方法
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入数字：");
        int num = sc.nextInt();
        int temp = num;
        int x = 0;
        while (num != 0) {
            int ge = temp % 10;//(创建个临时值temp，不让num值改变)
            x = x * 10 + ge;
            temp = temp / 10;
        }
        if (x == num) {
            System.out.println("是回文数");
        } else {
            System.out.println("不是回文数");

            sc.close();
        }
    }
   // 自定义的 main1 方法
    public static void main1(String[] args) {
        // 3. 在 main1 方法里，虽然 import 已经有了，但需要重新创建 Scanner 对象
        // 因为 main 里的 sc 是局部变量，这里访问不到
        Scanner sc = new Scanner(System.in);
        System.out.println("我是 main1 方法，请输入年龄：");
        int age = sc.nextInt();
        System.out.println("你的年龄是：" + age);

        sc.close();
    }

    // 自定义的 main2 方法
    public static void main2(String[] args) {
        // 同理，这里也需要 new 一个 Scanner
        Scanner sc = new Scanner(System.in);
        System.out.println("我是 main2 方法，请输入爱好：");
        String hobby = sc.next();
        System.out.println("你的爱好是：" + hobby);

        sc.close();
    }


    /*
    for循环+continue，直接跳过本轮循环，将上次循环结果代入并输出；
    break为直接结束整个循环
     */
    public static void main3(String[] args) {
        // 创建Scanner对象用于接收用户输入
        Scanner sc = new Scanner(System.in);
        // 提示用户输入数字
        System.out.println("请输入数字：");
        // 读取用户输入的整数
        int num = sc.nextInt();
        // 保存原始数字的副本，用于后续比较
        int temp = num;
        // 用于存储反转后的数字
        int reversedNum = 0;

        // 循环处理数字的每一位
        while (temp != 0) {
            // 获取当前最后一位数字
            int digit = temp % 10;
            // 将已反转的数字左移一位，并加上当前数字
            reversedNum = reversedNum * 10 + digit;
            // 去除已处理的最后一位数字
            temp = temp / 10;
        }

        // 比较反转后的数字与原始数字是否相等
        if (reversedNum == num) {
            // 如果相等，则是回文数
            System.out.println("是回文数");
        } else {
            // 如果不相等，则不是回文数
            System.out.println("不是回文数");
        }

        // 关闭Scanner对象，释放资源
        sc.close();
    }



    //数组：记录多个变量的方法，定义的值与定义的类型一致；定义完的数组长度不变
    public static void main4(String[] args) {
        int[] arr1 =/*new int[]为完整写法，可省略*/{1, 2, 3, 4, 5};
    }

//打印数组
    public static void main5(String[] args){
        int []arr2={1,2,3,4,5,};
        for (int i1=0;i1<arr2.length;i1++) {
            System.out.println(arr2[i1]);
            //数组名加.fori直接自动补全
            //动态初始化：int [] arr=new int[2]；后面为数组长度
            //数组名[索引]=数据
        //Random r=new random();
        //int num=r.nextInt(100)+i;


                    // 1. 声明并初始化一个二维数组
                    // 方式一：静态初始化（已知所有元素）
                    int[][] matrix = {
                            {1, 2, 3, 4},    // 第 0 行
                            {5, 6, 7, 8},    // 第 1 行
                            {9, 10, 11, 12}  // 第 2 行
                    };
                    // 此时数组是一个 3行 4列 的矩阵

                    System.out.println("------ 基础访问与打印 ------");
                    // 访问特定元素：matrix[行索引][列索引]
                    // 注意：索引从 0 开始
                    System.out.println("第1行第2列的元素是: " + matrix[0][1]); // 输出 2
                    System.out.println("第3行第4列的元素是: " + matrix[2][3]); // 输出 12

                    System.out.println("\n------ 使用双重循环遍历数组 ------");
                    // 获取行数：matrix.length
                    // 获取某行的列数：matrix[i].length

                    for (int i = 0; i < matrix.length; i++) { // 遍历行
                        for (int j = 0; j < matrix[i].length; j++) { // 遍历列
                            System.out.print(matrix[i][j] + "\t"); // \t 是制表符，用于对齐
                        }
                        System.out.println(); // 每行结束后换行
                    }

                    System.out.println("\n------ 动态初始化与修改 ------");
                    // 方式二：动态初始化（先指定大小，后续赋值）
                    // 创建一个 2行 3列 的数组，默认值都是 0
                    int[][] dynamicArray = new int[2][3];

                    // 修改元素
                    dynamicArray[0][0] = 10;
                    dynamicArray[0][2] = 20;
                    dynamicArray[1][1] = 30;

                    // 打印动态数组
                    for (int i = 0; i < dynamicArray.length; i++) {
                        for (int j = 0; j < dynamicArray[i].length; j++) {
                            System.out.print(dynamicArray[i][j] + " ");
                        }
                        System.out.println();
                    }

                    System.out.println("\n------ 不规则数组（锯齿数组）------");
                    // Java 的二维数组每一行的列数可以不同
                    // 定义一个包含 3 行的数组，但暂时不定义列
                    int[][] jaggedArray = new int[3][];

                    jaggedArray[0] = new int[2]; // 第 0 行有 2 列
                    jaggedArray[1] = new int[4]; // 第 1 行有 4 列
                    jaggedArray[2] = new int[1]; // 第 2 行有 1 列

                    // 赋值
                    jaggedArray[0][1] = 5;
                    jaggedArray[1][2] = 15;
                    jaggedArray[2][0] = 25;

                    // 打印不规则数组
                    for (int i = 0; i < jaggedArray.length; i++) {
                        for (int j = 0; j < jaggedArray[i].length; j++) {
                            System.out.print("[" + i + "][" + j + "]=" + jaggedArray[i][j] + " ");
                        }
                        System.out.println();
                    }
                }
            }

//方法
    public static void main6(String[] args) {
        //方法：完成特定功能的代码块，可以重复调用（定义方法三问：我的目的是什么，我需要什么条件，需不需要返回值）
        //方法定义：修饰符 返回值类型 方法名（参数列表）{方法体}
        //方法调用：方法名（参数列表）
        //方法重载：方法名相同，参数列表不同（参数个数不同，参数类型不同，参数顺序不同）
        //方法传参：基本数据类型传值，引用数据类型传引用
        //方法递归：方法自己调用自己，需要设置出口条件
        //方法返回值：return语句，可以返回基本数据类型和引用数据类型
        //定义一个方法求长方形周长
        getlength(10,20);//实参
    }
    public static void getlength(int length,int width){
        int sumlength=2*(length+width);//形参
        System.out.println("长方形的周长为："+sumlength);
    }
}



