/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CANDIDATEMANAGERMENT;

/**
 *
 * @author Tran
 */
import java.util.Scanner;
public class PROGRAM 
{
    static CANDIDATEMANAGER list=new CANDIDATEMANAGER();
    static Scanner sc=new Scanner(System.in);
    static void Menu(int menuitem)
    {
        String CandidateCode;
        switch (menuitem) 
        {
            case 1 ->             
            {
                list.Nhap();
            }
            case 2 ->             
            {
                list.Xuat();
            }
            case 3 ->             
            { 
                System.out.println("Nhap ma ung vien can tim");
                CandidateCode=sc.nextLine();
                list.Tim(CandidateCode).Xuat();
            }
            case 4 ->             
            {
                System.out.println("Nhap ma ung vien can xoa");
                CandidateCode=sc.nextLine();
                list.Xoa(CandidateCode);
            }
            case 5 ->             
            {
                list.WRITEDATA();
            }
            case 6 ->             
            {
                list.READDATA();
            }
            default -> throw new IllegalArgumentException("Unexpected value: " + menuitem);
        }
    }
    public static void main(String[] args) 
    {
        char c='y';
        while(c=='y')
        {
            System.out.println("1. Nhap thong tin ung vien");
            System.out.println("2. Xuat thong tin ung vien");
            System.out.println("3. Tim ung vien");
            System.out.println("4. Xoa ung vien");
            System.out.println("5. Ghi ung vien vao file");
            System.out.println("6. Doc file ");
            System.out.print("Chon tu 1->6 de thuc hien cac chuc nang tren Menu:");
            int menuitem;
            menuitem=Integer.parseInt(sc.nextLine());
            Menu(menuitem);
            System.out.print("Nhap ky tu 'y' ve menu va phim bat ky de ket thuc");
            c=sc.nextLine().toLowerCase().charAt(0);
        }
    }
}