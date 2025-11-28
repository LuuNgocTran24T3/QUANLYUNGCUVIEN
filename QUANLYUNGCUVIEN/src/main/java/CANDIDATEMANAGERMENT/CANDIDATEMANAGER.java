/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CANDIDATEMANAGERMENT;

/**
 *
 * @author Tran
 */
import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
public class CANDIDATEMANAGER implements ICANDIDATE
{
    private final HashMap<String, CANDIDATE> LISTCANDIDATE;
    @Override
    public void READDATA() 
    {
        try 
        {
            FileReader fr = new FileReader(filename);
            BufferedReader br = new BufferedReader(fr);
            String infor;
            SimpleDateFormat d=new SimpleDateFormat("dd/MM/yyyy");
            while((infor = br.readLine()) != null)
            {
                String [] arrayInfor=infor.split(",");
                CANDIDATE candidate=GetCandidate(arrayInfor);
                this.LISTCANDIDATE.put(candidate.getCandidateCode(), candidate);
            }
            fr.close();
        } 
        catch (IOException e) {}
    }
    public CANDIDATE GetCandidate(String [] arrayInfor)
    {
        try 
        {
            SimpleDateFormat d=new SimpleDateFormat("dd/MM/yyyy");
            int typeCanDidate=Integer.parseInt(arrayInfor[0]);
            String CandidateCode=arrayInfor[1];
            String HoTen=arrayInfor[2];
            Date NgaySinh=d.parse(arrayInfor[3]);
            String DiChi=arrayInfor[4];
            String QueQuan=arrayInfor[5];
            String SoDienThoai=arrayInfor[6];
            String Email=arrayInfor[7];
            switch (typeCanDidate) 
            {
                case 1 -> 
                {
                    int SoNamKinhNghiem=Integer.parseInt(arrayInfor[8]);
                    String kyNang=arrayInfor[9];
                    String NoiLamViec=arrayInfor[10];
                    return new EXPERIENCE(SoNamKinhNghiem,kyNang,NoiLamViec,CandidateCode, HoTen,NgaySinh,DiChi,QueQuan,SoDienThoai,Email);
                }
                case 2 -> 
                {
                    int NamTotNghiep=Integer.parseInt(arrayInfor[8]);
                    String XepLoai=arrayInfor[9];
                    String TruongTotNghiep=arrayInfor[10];
                    return new FRESHER(NamTotNghiep,XepLoai,TruongTotNghiep,CandidateCode, HoTen,NgaySinh,DiChi,QueQuan,SoDienThoai,Email);
                }
                case 3 -> 
                {
                    int NamDuKienTN=Integer.parseInt(arrayInfor[8]);
                    String NganhHoc=arrayInfor[9];
                    String HocKy=arrayInfor[10];
                    String TruongTN=arrayInfor[11];
                    return new INTERN(NamDuKienTN, NganhHoc, HocKy, TruongTN, CandidateCode, HoTen, NgaySinh, DiChi, QueQuan, SoDienThoai, Email);
                }
                default -> throw new AbstractMethodError();
            }
        } 
        catch (NumberFormatException | ParseException e){}
        return null;
    }
    @Override
    public void WRITEDATA(){
        FileWriter fw=null;
        try 
        {
            fw = new FileWriter(filename);
            String infor="";
            for(CANDIDATE candidate: this.LISTCANDIDATE.values() )
            {
                SimpleDateFormat d=new SimpleDateFormat("dd/MM/yyyy");
                String inforstaff=candidate.getCandidateCode()+ ","+candidate.profile.getHoTen()+ ","+ d.format(candidate.profile.getNgaySinh())+","+candidate.profile.getDiChi()+ ","+candidate.profile.getQueQuan()+","+candidate.profile.getSoDienThoai()+ "," +candidate.profile.getEmail();
                switch (candidate) 
                {
                    case EXPERIENCE exp -> infor +="1,"+ inforstaff + "," + exp.getSoNamKinhNghiem() + ","+exp.getKyNang() + ","+exp.getNoiLamViec()+"\n";
                    case FRESHER fresher -> infor +="2,"+ inforstaff + ","+ fresher.getNamTotNghiep()+","+fresher.getXepLoai()+ ","+fresher.getTruongTotNghiep()+"\n";
                    case INTERN intern -> infor +="3,"+ inforstaff + ","+intern.getNamDuKienTN()+","+intern.getNganhHoc()+","+ intern.getHocKy()+ ","+ intern.getTruongTN()+"\n";
                    default -> throw new AbstractMethodError();
                }
            }
            fw.write(infor);
            fw.close();
        }
        catch (IOException e) {}
        finally {}
    }
    public CANDIDATEMANAGER()
    {
        this.LISTCANDIDATE=new HashMap<>();
    }
    public void Nhap()
    {
        Scanner sc=new Scanner(System.in);
        char c='y';
        System.out.print("Nhap thong tin ung cu vien");
        while(c=='y')
        {
            CANDIDATE candidate;
            char type=' ';
            System.out.print("Nhap ky tu 'e' Experience, 'f' Fresher, 'i' Intern");
            type=sc.nextLine().toLowerCase().charAt(0);
            switch (type)
            {
                case 'e' ->                 
                {
                    candidate=new EXPERIENCE();
                }
                case 'f' ->                 
                {
                    candidate=new FRESHER();
                }
                case 'i' ->                 
                {
                    candidate=new INTERN();
                }
                default -> throw new IllegalArgumentException("khong phai gia tri mong cua truong hop tren: " + type);
                }
            candidate.Nhap();
            this.LISTCANDIDATE.put(candidate.getCandidateCode(),candidate);
            System.out.println("Nhap ky tu 'y' de tiep tuc nhap va phim bat ky de ket thuc");
            String s=sc.nextLine().toLowerCase().trim();
            c=s.charAt(0);
        }
    }
    public void Xuat()
    {
        for(CANDIDATE candidate: this.LISTCANDIDATE.values() )
        candidate.Xuat();
    }
    public void Xoa(String StaffCode)
    {
        this.LISTCANDIDATE.remove(StaffCode);
    }
    public CANDIDATE Tim(String StaffCode){
        return this.LISTCANDIDATE.get(StaffCode);
    }
}