package wang.yuzhang;

import java.util.Scanner;

/***********************************
 * @author: YuZhangWang
 * @date: 2021/9/5 21:36
 * @link: https://www.yuzhang.wang/
 ***********************************/
public class Test0593
{
    public static void main(String[] args)
    {
        Scanner Input = new Scanner(System.in);
        System.out.println("输入的一个大于等于0的整数:");
        int Number = Input.nextInt();
        if (Number < 0)
        {
            System.out.println("输入不合法");
            return;
        }
        else
        {
            F1(Number);
        }
        F2();
    }

    public static void F1(int Count)
    {
        System.out.print("倒序数字为:");
        while (Count > 0)
        {
            int MiddleValue = Count % 10;
            Count = Count / 10;
            System.out.print(MiddleValue);
        }
        System.out.println();
    }

    public static void F2()
    {
        System.out.println("三位数之间的水仙花数为:");
        for (int Count = 100; Count < 1000; Count++)
        {
            int FirstValue = Count / 100;
            int SecondValue = Count / 10 % 10;
            int ThirdValue = Count % 10;
            if (FirstValue * FirstValue * FirstValue + SecondValue * SecondValue * SecondValue +
                    ThirdValue * ThirdValue * ThirdValue ==
                Count)
            {
                System.out.println(Count);
            }
        }
    }
}
