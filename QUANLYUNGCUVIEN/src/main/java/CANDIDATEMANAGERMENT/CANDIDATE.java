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
    public CANDIDATE(String CandidateCode, String HoTen, Date NgaySinh, String DiChi, String QueQuan, String SoDienThoai, String Email) 
    {
        this.CandidateCode = CandidateCode;
        profile=new PROFILE(HoTen, NgaySinh, DiChi, QueQuan, SoDienThoai, Email);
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
        try 
        {
            System.out.print("Nhap thong tin chung cua lop Candidate");
            System.out.print("Nhap CandidateCode:");
            this.CandidateCode=this.sc.nextLine();
            this.profile.Nhap();
        }
        catch (Exception e){}
    }
    public void Xuat()
    {
        try 
        {
            this.profile.Xuat();
            System.out.print("Xuat thong tin chung cua lop STAFF");
            System.out.println("StaffCode:"+this.CandidateCode);
            this.profile.Xuat();
        }
        catch (Exception e){}
    }

    Object getMa() 
    {
        throw new UnsupportedOperationException("Not supported yet.");
    }
} 
 