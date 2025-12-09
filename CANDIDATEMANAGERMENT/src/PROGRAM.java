import java.util.Scanner;
public class PROGRAM 
{
    public static CANDIDATEMANAGER list=new CANDIDATEMANAGER();
    public static Scanner sc=new Scanner(System.in);
    
    public static void ShowMenu() {
        System.out.println("MENU QUAN LY UNG VIEN");
        System.out.println("1. Nhap thong tin ung vien");
        System.out.println("2. Xuat thong tin ung vien");
        System.out.println("3. Tim ung vien");
        System.out.println("4. Xoa ung vien");
        System.out.println("5. Ghi ung vien vao file");
        System.out.println("6. Doc file");
        System.out.println("0. Thoat chuong trinh");
    }
    
    public static void PressEnterToContinue() 
    {
        System.out.println("Nhan Enter de tiep tuc");
        sc.nextLine();
    }
    
    public static void Menu(int menuitem)
    {
        String CandidateCode;
        switch (menuitem) 
        {
            case 1:          
            {
                list.Nhap();
                System.out.println("Da nhap xong thong tin ung vien!");
                break;
            }
            case 2:            
            {
                list.Xuat();
                break;
            }
            case 3: 
            {
                System.out.println("Nhap ma ung vien can tim:");
                CandidateCode = sc.nextLine().trim();
                CANDIDATE found = list.Tim(CandidateCode);
                if (found != null) 
                {
                    System.out.println("Thong tin ung vien tim thay:");
                    found.Xuat();
                } 
                else 
                    System.out.println("Khong tim thay ung vien co ma: " + CandidateCode);
                break;
            }
            case 4: 
            {
                System.out.println("Nhap ma ung vien can xoa:");
                CandidateCode = sc.nextLine().trim();
                CANDIDATE found = list.Tim(CandidateCode);
                if (found != null) 
                {
                    list.Xoa(CandidateCode);
                    System.out.println("Da xoa ung vien " + CandidateCode + " thanh cong!");
                }
                else 
                    System.out.println("Khong tim thay ung vien de xoa: " + CandidateCode);
                break;
            }
            case 5:           
            {
                list.WRITEDATA();
                System.out.println("Da luu du lieu vao file thanh cong!");
                break;
            }
            case 6:           
            {
                list.READDATA();
                System.out.println("Da doc du lieu tu file thanh cong!");
                break;
            }
            default: 
                System.out.println("Lua chon khong hop le!");
        }
    }
    public static void main(String[] args) 
    {
        int choice;
        System.out.println(" CHUONG TRINH QUAN LY UNG VIEN ");
        do {
            ShowMenu();
            System.out.print("Nhap lua chon cua ban: ");
            try 
            {
                choice = Integer.parseInt(sc.nextLine());    
                if(choice == 0) 
                {
                    System.out.println("CAM ON BAN DA SU DUNG CHUONG TRINH!");
                    break;
                }
                if(choice >= 1 && choice <= 6) 
                {
                    Menu(choice);
                    PressEnterToContinue();
                } 
                else 
                {
                    System.out.println("Lua chon khong hop le! Vui long chon tu 0-6.");
                    PressEnterToContinue();
                }
            } 
            catch(NumberFormatException e) 
            {
                System.out.println("Loi: Vui long nhap so nguyen!");
                choice = -1;
                PressEnterToContinue();
            } 
            catch(Exception e) 
            {
                System.out.println("Loi: " + e.getMessage());
                choice = -1;
                PressEnterToContinue();
            }
        } 
        while(choice != 0);
        sc.close();
    }
}