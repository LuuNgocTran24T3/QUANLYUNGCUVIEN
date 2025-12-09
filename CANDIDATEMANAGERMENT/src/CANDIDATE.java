import java.util.Date;
import java.util.Scanner;
public class CANDIDATE
{
    protected String CandidateCode;
    protected PROFILE profile;
    protected Scanner sc=new Scanner(System.in);
    public CANDIDATE() 
    {
        profile =new PROFILE();
    }
    public CANDIDATE(String CandidateCode, String HoTen, Date NgaySinh, String DiaChi, String QueQuan, String SoDienThoai, String Email) 
    {
        this.CandidateCode = CandidateCode;
        profile=new PROFILE(CandidateCode, HoTen, NgaySinh, DiaChi, QueQuan, SoDienThoai, Email);
    }
    public String getCandidateCode() 
    {
        return CandidateCode;
    }
    public void setCandidateCode(String CandidateCode) 
    {
        this.CandidateCode = CandidateCode;
    }
    public void Nhap()
    {
        System.out.println("Nhap thong tin chung cua lop Candidate");
        System.out.println("Nhap CandidateCode:");
        this.CandidateCode=this.sc.nextLine();
        this.profile.Nhap();
    }
    public void Xuat()
    {
        System.out.println("Xuat thong tin chung cua lop Candidate");
        System.out.println("CandidateCode:"+this.CandidateCode);
        this.profile.Xuat();
    }
}
 