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
import java.util.Date;
public class FRESHER extends CANDIDATE
{
    private int NamTotNghiep;
    private String XepLoai;
    private String TruongTotNghiep;
    public int getNamTotNghiep() 
    {
        return NamTotNghiep;
    }
    public void setNamTotNghiep(int NamTotNghiep) 
    {
        this.NamTotNghiep = NamTotNghiep;
    }
    public String getXepLoai() 
    {
        return XepLoai;
    }
    public void setXepLoai(String XepLoai) 
    {
        this.XepLoai = XepLoai;
    }
    public String getTruongTotNghiep() 
    {
        return TruongTotNghiep;
    }
    public void setTruongTotNghiep(String TruongTotNghiep) 
    {
        this.TruongTotNghiep = TruongTotNghiep;
    }
    public FRESHER() 
    {
        super();
    }
    public FRESHER(int NamTotNghiep, String XepLoai, String TruongTotNghiep, String CandidateCode, String HoTen, Date NgaySinh, String DiChi, String QueQuan, String SoDienThoai, String Email) 
    {
        super(CandidateCode, HoTen, NgaySinh, DiChi, QueQuan, SoDienThoai, Email);
        this.NamTotNghiep = NamTotNghiep;
        this.XepLoai = XepLoai;
        this.TruongTotNghiep = TruongTotNghiep;
    }
    @Override
    public void Nhap() 
    {
        super.Nhap();
        System.out.println("nhap thong tin chung cua lop con Fresher");
        System.out.print("Nhap nam tot nghiep:");
        this.NamTotNghiep=Integer.parseInt(super.sc.nextLine());
        System.out.print("Nhap Xep loai:");
        this.XepLoai=super.sc.nextLine();
        System.out.print("Nhap truong tot nghiep:");
        this.TruongTotNghiep=super.sc.nextLine();
    }
    @Override
    public void Xuat()
    {
        super.Xuat();
        System.out.println("Xuat thong tin chung cua lop con Fresher");
        System.out.println("Nam tot nghiep:"+this.NamTotNghiep);
        System.out.println("Xep loai:"+this.XepLoai);
        System.out.println("Truong tot nghiep:"+this.TruongTotNghiep);
    }
}