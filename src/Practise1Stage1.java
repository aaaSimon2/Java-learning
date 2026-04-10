import java.util.Scanner;
public class Practise1Stage1 {
    public static void main(String[] args) {
//
//        int a = 1;
//        a = 20;
//        System.out.println(a);
//    }
//}
//单行注释
/*多行注释
关键字全部小写*/
//关键字（例如class）


        //byte取值范围为：-127到128
        int count = 0;
        count = count + 1;
        //long的整形要在结尾处加大写L
        long n = 999999999L;
        //float的浮点数需要再尾部加上大写F
        float a = 10.6F;
        System.out.println(n);
    }

//    public static void main(String[] args) {
//        String name = "黑马白马";
//        int age = 19;
//        char gender = '男';
//        double height = 173.5;
//        boolean single = true;
//        System.out.println(name);
//        System.out.println(age);
//        System.out.println(gender);
//        System.out.println(height);
//        System.out.println(single);

    /*标识符：
          由数字，字母，下划线或美元符$组成
          不能以数字开头
          不能是关键字
          区分大小写
         */
    /*小驼峰命名法（方法，变量）：
        内容为一个单词时，全部小写，为多个单词时，第一个单词小写，其他单词开头字母大写
      大驼峰命名法（类）：
        一个单词和多个单词时，首字母都大写
     */
//        Scanner sc = new Scanner(System.in);
//        System.out.println("请输入整数");
//        int i = sc.nextInt();
//
//        System.out.println(i);
//
//        System.out.println(3 + 2);
//        System.out.println(2 / 2);//(2.0 / 2)
//        //整数参与计算结果为整数，小数参与计算结果为小数
//        System.out.println(2 % 1);
//    }
    //如果小数参与计算，结果可能不准确

    //求出三位数的个十百位数


    public static void main1(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个三位数");
        int number = sc.nextInt();
        int ge = number % 10;
        int shi = number / 10 % 10;
        int bai = number / 100 % 10;
    /*公式：个位：数字%10
           十位：数字/10%10
           百位：数字/100%10
     */
        System.out.println("个位数为：" + ge);
        System.out.println("十位数为：" + shi);
        System.out.println("百位数为：" + bai);
    }

    /*隐式转换：小范围转大范围；取值范围：byte《short《int《long《float《double
            数据类型不一样要转换成相同类型再计算
            取值范围小的会转换到大一级的，再运算
            byte，short，char三种类型的数据在运算时，会先提升到int，再进行运算
     强制转换：注意数值范围，超过会导致数值错误
            byte b1=10      byte b2=20
            byte result=（byte)(b1+b2)

            +运算中只要有字符串就位拼接操作，a的ascll码为97；A的为65
     */

    public static void main2(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 10;
        int b = 10;
        boolean result = ++a < 5 && ++b < 5;
        System.out.println(result);
        System.out.println(a);//11
        System.out.println(b);//10
    /*短路逻辑运算符：只要前面满足条件，后面就不执行；
      &&：左边为false，右边无论真假，结果都为false
      ||：左边为true，右边无论真假，结果都为true
      数字6：伟大的数字
        键盘录入俩数，如果其中一个为6，则双出结果为true；如果他们的和为六的倍数，则结果也为true
     */
        System.out.println("请输入一个数字：");
        int num1 = sc.nextInt();
        System.out.println("请输入一个数字：");
        int num2 = sc.nextInt();
        System.out.println(num1 == 6 || num2 == 6 || (num1 + num2) % 6 == 0);
    }


    public static void main3(String[] args) {

        boolean islightgreen = false;
        boolean islightyellow = false;
        boolean islightred = true;
        if (islightgreen) {


            {
                System.out.println("go,go,go");
            }
            if (islightyellow) {
                System.out.println("hold on");
            }
            if (islightred) {
                System.out.println("stop");
            }
        }
    }


    //机票查询


    public static void main4(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("输入数字进行选择");
        int choice = sc.nextInt();
        switch (choice) {

//        case 1:
//            System.out.println("机票查询");
//            break
            case 1 -> System.out.println("机票查询");
            case 2 -> System.out.println("机票预订");
            case 3 -> System.out.println("机票改签");
            default -> System.out.println("退出操作");
        }


        //for循环   打印一到五
        for (int i = 1; i < 6; i++) {
            System.out.println("第" + i + "次为" + i);
        }
    }
}

