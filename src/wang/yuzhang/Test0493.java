package wang.yuzhang;

/***********************************
 * @author: YuZhangWang
 * @date: 2021/9/3 17:23
 * @link: https://www.yuzhang.wang/
 ***********************************/
public class Test0493
{
    public static void main(String[] args)
    {
        F5();
    }

    public static void F5()
    {
        for (int Index = 1; Index < 10; Index++)
        {
            for (int InnerIndex = 1; Index < 10; InnerIndex++)
            {
                if (Index == InnerIndex)
                {
                    System.out.println(InnerIndex + "*" + Index + "=" + Index * InnerIndex);
                    break;
                }
                else
                {
                    System.out.print(InnerIndex + "*" + Index + "=" + Index * InnerIndex + "  ");
                }
            }
        }
    }
}