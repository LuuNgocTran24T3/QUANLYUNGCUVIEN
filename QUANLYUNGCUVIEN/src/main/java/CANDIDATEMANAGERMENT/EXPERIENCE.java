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
public class EXPERIENCE extends CANDIDATE
{
    private int SoNamKinhNghiem;
    private String kyNang;
    private String NoiLamViec;
    public int getSoNamKinhNghiem() 
    {
        return SoNamKinhNghiem;
    }
    public void setSoNamKinhNghiem(int SoNamKinhNghiem) 
    {
        this.SoNamKinhNghiem = SoNamKinhNghiem;
    }
    public String getKyNang() 
    {
        return kyNang;
    }
    public void setKyNang(String kyNang) 
    {
        this.kyNang = kyNang;
    }
    public String getNoiLamViec() 
    {
        return NoiLamViec;
    }
    public void setNoiLamViec(String NoiLamViec) 
    {
        this.NoiLamViec = NoiLamViec;
    }
    public EXPERIENCE() 
    {
        super();
    }
    public EXPERIENCE(int SoNamKinhNghiem, String kyNang, String NoiLamViec, String CandidateCode,String HoTen, Date NgaySinh, String DiChi, String QueQuan, String SoDienThoai, String Email)
    {
        super(CandidateCode, HoTen, NgaySinh, DiChi, QueQuan, SoDienThoai, Email);
        this.SoNamKinhNghiem = SoNamKinhNghiem;
        this.kyNang = kyNang;
        this.NoiLamViec = NoiLamViec;
    }
    @Override
    public void Nhap(){
        super.Nhap();
        System.out.println("Nhap thong tin chung cua lop con Experience");
        System.out.print("Nhap so nam kinh nghiem:");
        this.SoNamKinhNghiem=Integer.parseInt(super.sc.nextLine());
        System.out.print("Nhap ky nang:");
        this.kyNang=super.sc.nextLine();
        System.out.print("Nhap noi lam viec:");
        this.NoiLamViec=super.sc.nextLine();
    }
    @Override
    public void Xuat()
    {
        super.Xuat();
        System.out.println("Xuat thong tin chung cua lop con Experience");
        System.out.println("So nam kinh nghiem:"+this.SoNamKinhNghiem);
        System.out.println("Ky nang:"+this.kyNang);
        System.out.println("Noi lam viec:"+this.NoiLamViec);
    }
}