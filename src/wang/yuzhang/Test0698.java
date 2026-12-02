package wang.yuzhang;

import java.util.Scanner;

/***********************************
 * @author: YuZhangWang
 * @date: 2021/9/8 21:29
 * @link: https://www.yuzhang.wang/
 ***********************************/
public class Test0698
{
    public static void main(String[] args)
    {
        // 酒店住房管理系统
        System.out.println("欢迎使用 Xxx 酒店住房管理系统");

        // 菜单: 入住, 退房, 显示房间状态, 退出系统
        ShowMenu();
    }

    private static void ShowMenu()
    {
        while (true)
        {
            System.out.println("菜单： 1：入住\n\t  2：退房\n\t  3：显示房间状态\n\t  4：退出系统\n");

            int Index = new Scanner(System.in).nextInt();
            if (Index == 4)
            {
                break;
            }
            else if (Index == 1)
            {
                CheckIn();
            }
            else if (Index == 2)
            {
                CheckOut();
            }
            else if (Index == 3)
            {
                ShowStatus();
            }
        }
    }

    /**
     * 初始, 酒店共4层，每层6个单人间
     */
    public static String[][] Rooms = new String[4][6];

    // 入住(已有人住的房间不能再住人)
    public static void CheckIn()
    {
        System.out.println("酒店共4层，每层6个单人间，请输入楼层号（1-4）：");
        int FloorNumber = new Scanner(System.in).nextInt() - 1;
        while (FloorNumber < 0 || FloorNumber > 3)
        {
            System.out.println("输入楼层号有误！请重新输入：");
            FloorNumber = new Scanner(System.in).nextInt() - 1;
        }
        System.out.println("请输入房间号（1-6）：");
        int Room = new Scanner(System.in).nextInt() - 1;
        while (Room < 0 || Room > 5)
        {
            System.out.println("输入房间号有误！请重新输入：");
            Room = new Scanner(System.in).nextInt() - 1;
        }

        if (Rooms[FloorNumber][Room] == null)
        {
            Rooms[FloorNumber][Room] = "已入住";
            System.out.println("入住成功");
        }
        else
        {
            System.out.println("重新输入，房间已经被占用");
        }
    }

    // 退房(没有人住的房间不需要退房)
    public static void CheckOut()
    {
        System.out.println("请输入退房楼层号：");
        int FloorNumber = new Scanner(System.in).nextInt() - 1;
        while (FloorNumber < 0 || FloorNumber > 3)
        {
            System.out.println("输入楼层号有误！请重新输入：");
            FloorNumber = new Scanner(System.in).nextInt() - 1;
        }
        System.out.println("请输入退房房间号：");
        int RoomNumber = new Scanner(System.in).nextInt() - 1;
        while (RoomNumber < 0 || RoomNumber > 5)
        {
            System.out.println("输入房间号有误！请重新输入：");
            RoomNumber = new Scanner(System.in).nextInt() - 1;
        }

        if (Rooms[FloorNumber][RoomNumber] != null)
        {
            Rooms[FloorNumber][RoomNumber] = null;
            System.out.println("退房成功");
        }
        else
        {
            System.out.println("房间为空，请重新选择退房");
        }
    }

    // 房间状态
    public static void ShowStatus()
    {
        System.out.println("======================房间状态=====================");
        for (int Index = 0; Index < Rooms.length; Index++)
        {
            System.out.print("房号:\t");
            for (int InnerIndex = 0; InnerIndex < Rooms[Index].length; InnerIndex++)
            {
                System.out.print(Index + "" + InnerIndex + "\t\t");
            }
            System.out.println();
            System.out.print("状态:\t");
            for (int InnerIndex = 0; InnerIndex < Rooms[Index].length; InnerIndex++)
            {
                String Status = Rooms[Index][InnerIndex];
                Status = Status == null ? "空" : Status;
                System.out.print(Status + "\t\t");
            }
            System.out.println();
        }
        System.out.println("==================================================");
    }
}