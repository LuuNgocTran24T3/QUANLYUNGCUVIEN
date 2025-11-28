/* 
* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change 
this license 
* Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this 
template 
*/ 
package CANDIDATEMANAGERMENT; 
/** 
* 
* @author Tran 
*/ 
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
public class PROFILE 
{
    private String HoTen;
    private Date NgaySinh;
    private String DiChi;
    private String QueQuan;
    private String SoDienThoai;
    private String Email;
    private Scanner SC;
    public String getHoTen() 
    {
        return HoTen;
    }
    public void setHoTen(String HoTen) 
    {
        this.HoTen = HoTen;
    }
    public Date getNgaySinh() 
    {
        return NgaySinh;
    }
    public void setNgaySinh(Date NgaySinh) 
    {
        this.NgaySinh = NgaySinh;
    }
    public String getDiChi() 
    {
        return DiChi;
    }
    public void setDiChi(String DiChi) 
    {
        this.DiChi = DiChi;
    }
    public String getQueQuan() 
    {
        return QueQuan;
    }
    public void setQueQuan(String QueQuan) 
    {
        this.QueQuan = QueQuan;
    }
    public String getEmail() 
    {
        return Email;
    }
    public void setEmail(String Email) 
    {
        this.Email = Email;
    }
    public PROFILE(String HoTen, Date NgaySinh, String DiChi, String QueQuan, String SoDienThoai, String Email) 
    {
        this.HoTen = HoTen;
        this.NgaySinh = NgaySinh;
        this.DiChi = DiChi;
        this.QueQuan = QueQuan;
        this.SoDienThoai = SoDienThoai;
        this.Email = Email;
        this.SC=new Scanner(System.in);
    }
    public String getSoDienThoai() {
        return SoDienThoai;
    }
    public void setSoDienThoai(String SoDienThoai) {
        this.SoDienThoai = SoDienThoai;
    }
    public PROFILE() 
    { 
        this.SC=new Scanner(System.in);
    }
    public void Nhap()
        {
            try 
            {
                System.out.print("Nhap Ho ten:");
                this.HoTen=this.SC.nextLine();
                SimpleDateFormat d=new SimpleDateFormat("dd/MM/yyyy");
                System.out.print("Nhap ngay sinh:");
                this.NgaySinh= d.parse(this.SC.nextLine());
                System.out.print("Nhap Dia chi:");
                this.DiChi=this.SC.nextLine();
                System.out.print("Nhap Que quan:");
                this.QueQuan=this.SC.nextLine();
                System.out.print("Nhap So dien thoai:");
                this.SoDienThoai=this.SC.nextLine();
                System.out.print("Nhap Email:");
                this.Email=this.SC.nextLine();
            } 
            catch (ParseException e){}
        }
    public void Xuat()
    {
        SimpleDateFormat d=new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("ngay sinh="+d.format(this.NgaySinh));
    }
}