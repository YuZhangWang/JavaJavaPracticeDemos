package wang.yuzhang;

/***********************************
 * @author: YuZhangWang
 * @date: 2021/9/3 17:20
 * @link: https://www.yuzhang.wang/
 ***********************************/
public class Test0393
{
    public static void main(String[] args)
    {
        F4();
    }

    public static void F4()
    {
        int Sum = 0;
        int Index = 1;
        while (Index <= 100)
        {
            if (Index % 2 == 1)
            {
                Sum += Index;
            }
            Index++;
            System.out.println(Sum);
        }
    }
}