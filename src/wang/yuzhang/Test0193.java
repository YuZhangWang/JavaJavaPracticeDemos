package wang.yuzhang;

import java.util.Scanner;

/***********************************
 * @author: YuZhangWang
 * @date: 2021/9/3 16:32
 * @link: https://www.yuzhang.wang/
 ***********************************/
public class Test0193
{
    public static void main(String[] args)
    {
        int Flag01 = 1;
        while (true)
        {
            F1();
            Scanner Judge = new Scanner(System.in);
            System.out.println("是否继续输入?(输入1继续,输入0退出)");
            Flag01 = Judge.nextInt();
            if (Flag01 == 0)
            {
                break;
            }
            else if (Flag01 == 1)
            {
                continue;
            }
        }

        int Flag02 = 1;
        while (true)
        {
            F2();
            Scanner Judge = new Scanner(System.in);
            System.out.println("是否继续输入?(输入1继续,输入0退出)");
            Flag02 = Judge.nextInt();
            if (Flag02 == 0)
            {
                break;
            }
            else if (Flag02 == 1)
            {
                continue;
            }
        }
    }

    public static void F1()
    {
        Scanner Input01 = new Scanner(System.in);
        System.out.println("请输入英语分数:");
        int English = Input01.nextInt();
        if (English >= 0 && English < 60)
        {
            System.out.println("D");
        }
        else if (English >= 60 && English < 80)
        {
            System.out.println("C");
        }
        else if (English >= 80 && English < 90)
        {
            System.out.println("B");
        }
        else if (English >= 90 && English <= 100)
        {
            System.out.println("A");
        }
        else
        {
            System.out.println("分数不合法!");
        }
    }

    public static void F2()
    {
        Scanner Input02 = new Scanner(System.in);
        System.out.println("请输入语文数学分数,并以空格隔开:");
        int Chinese = Input02.nextInt();
        int Math = Input02.nextInt();
        if (Chinese >= 60 && Math >= 60)
        {
            System.out.println("都及格了");
        }
        else if (Chinese >= 60 & Math < 60)
        {
            System.out.println("只需补考数学");
        }
        else if (Math >= 60 && Chinese < 60)
        {
            System.out.println("只需补考语文");
        }
        else if (Chinese < 60 && Math < 60)
        {
            System.out.println("语文数学都需要补考");
        }
    }
}