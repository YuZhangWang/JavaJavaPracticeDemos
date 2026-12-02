package wang.yuzhang;

import java.util.Scanner;

/***********************************
 * @author: YuZhangWang
 * @date: 2021/9/3 16:32
 * @link: https://www.yuzhang.wang/
 ***********************************/
public class Test0293
{
    public static void main(String[] args)
    {
        int Flag = 1;
        while (true)
        {
            F3();
            Scanner Judge = new Scanner(System.in);
            System.out.println("是否继续输入?(输入1继续,输入0退出)");
            Flag = Judge.nextInt();
            if (Flag == 0)
            {
                break;
            }
            else if (Flag == 1)
            {
                continue;
            }
        }
    }

    public static void F3()
    {
        Scanner Input = new Scanner(System.in);
        System.out.println("输入年份和月份:");
        int Year = Input.nextInt();
        int Month = Input.nextInt();
        switch (Month)
        {
        case 1:
        case 3:
        case 5:
        case 7:
        case 8:
        case 10:
        case 12:
            System.out.println("31");
            break;
        case 4:
        case 6:
        case 9:
        case 11:
            System.out.println("30");
            break;
        case 2:
            if ((Year % 400 == 0) || (Year % 4 == 0 && Year % 100 != 0))
            {
                System.out.println("29");
            }
            else
            {
                System.out.println("28");
            }
        }
    }
}
