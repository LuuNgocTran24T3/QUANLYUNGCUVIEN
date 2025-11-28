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
public class INTERN extends CANDIDATE 
{
    private int NamDuKienTN;
    private String NganhHoc;
    private String HocKy;
    private String TruongTN;
    public int getNamDuKienTN() 
    {
        return NamDuKienTN;
    }
    public void setNamDuKienTN(int NamDuKienTN) 
    {
        this.NamDuKienTN = NamDuKienTN;
    }
    public String getNganhHoc() 
    {
        return NganhHoc;
    }
    public void setNganhHoc(String NganhHoc) 
    {
        this.NganhHoc = NganhHoc;
    }
    public String getHocKy() 
    {
        return HocKy;
    }
    public void setHocKy(String HocKy) 
    {
        this.HocKy = HocKy;
    }
    public String getTruongTN() 
    {
        return TruongTN;
    }
    public void setTruongTN(String TruongTN) 
    {
        this.TruongTN = TruongTN;
    }
    public INTERN() 
    {
        super();
    }
    public INTERN(int NamDuKienTN, String NganhHoc, String HocKy, String TruongTN, String CandidateCode, String HoTen, Date NgaySinh, String DiChi, String QueQuan, String SoDienThoai, String Email) 
    {
        super(CandidateCode, HoTen, NgaySinh, DiChi, QueQuan, SoDienThoai, Email);
        this.NamDuKienTN = NamDuKienTN;
        this.NganhHoc = NganhHoc;
        this.HocKy = HocKy;
        this.TruongTN = TruongTN;
    }
    @Override
    public void Nhap() 
    {
        super.Nhap();
        System.out.println("Nhap thong tin chung cua lop con Intern");
        System.out.print("Nhap nam du kien tot nghiep:");
        this.NamDuKienTN=Integer.parseInt(super.sc.nextLine());
        System.out.print("Nhap Nganh hoc:");
        this.NganhHoc=super.sc.nextLine();
        System.out.print("Nhap hoc ky:");
        this.HocKy=super.sc.nextLine();
        System.out.print("Nhap truong tot nghiep:");
        this.TruongTN=super.sc.nextLine();
    }
    @Override
    public void Xuat()
    {
        super.Xuat();
        System.out.println("Xuat thong tin chung cua lop con Intern");
        System.out.println("Nam du kien tot nghiep:"+this.NamDuKienTN);
        System.out.println("Nganh hoc:"+this.NganhHoc);
        System.out.println("hoc ky dang hoc:"+this.HocKy);
        System.out.println("Truong tot nghiep:"+this.TruongTN);
    }
}