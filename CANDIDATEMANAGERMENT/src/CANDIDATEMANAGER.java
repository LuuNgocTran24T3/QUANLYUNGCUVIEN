import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
public class CANDIDATEMANAGER implements ICANDIDATE
{
    private final HashMap<String, CANDIDATE> LISTCANDIDATE;
    private final String filename = "CANDIDATE.txt";
    public CANDIDATEMANAGER()
    {
        this.LISTCANDIDATE = new HashMap<>();
    }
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
        catch (Exception e) 
        {
            System.out.println("Loi doc file: " + e.getMessage());
        }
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
            String DiaChi=arrayInfor[4];
            String QueQuan=arrayInfor[5];
            String SoDienThoai=arrayInfor[6];
            String Email=arrayInfor[7];
            if(typeCanDidate==1)
                {
                int SoNamKinhNghiem=Integer.parseInt(arrayInfor[8]);
                String kyNang=arrayInfor[9];
                String NoiLamViec=arrayInfor[10];
                return new EXPERIENCE(SoNamKinhNghiem,kyNang,NoiLamViec,CandidateCode,HoTen,NgaySinh,DiaChi,QueQuan,SoDienThoai,Email);
                }
            else if(typeCanDidate==2)
                {
                int NamTotNghiep=Integer.parseInt(arrayInfor[8]);
                String XepLoai=arrayInfor[9];
                String TruongTotNghiep=arrayInfor[10];
                return new FRESHER(NamTotNghiep,XepLoai,TruongTotNghiep,CandidateCode,HoTen,NgaySinh,DiaChi,QueQuan,SoDienThoai,Email);
                }
            else if(typeCanDidate==3)
                {
                int NamDuKienTN=Integer.parseInt(arrayInfor[8]);
                String NganhHoc=arrayInfor[9];
                String HocKy=arrayInfor[10];
                String TruongTN=arrayInfor[11];
                return new INTERN(NamDuKienTN, NganhHoc, HocKy, TruongTN, CandidateCode,HoTen, NgaySinh, DiaChi, QueQuan, SoDienThoai, Email);
            }
        } 
        catch (Exception e) 
        {
            System.out.println("Loi phan tach du lieu: " + e.getMessage());
        }
        return null;
    }
    @Override
    public void WRITEDATA()
    {
        FileWriter fw=null;
        try 
        {
            fw = new FileWriter(filename);
            String infor="";
            for(CANDIDATE candidate: this.LISTCANDIDATE.values() )
            {
                SimpleDateFormat d=new SimpleDateFormat("dd/MM/yyyy");
                String baseInfo =
                        candidate.getCandidateCode() + "," +
                        candidate.profile.getHoTen() + "," +
                        d.format(candidate.profile.getNgaySinh()) + "," +
                        candidate.profile.getDiaChi() + "," +
                        candidate.profile.getQueQuan() + "," +
                        candidate.profile.getSoDienThoai() + "," +
                        candidate.profile.getEmail();
                if (candidate instanceof EXPERIENCE)
                    {
                        EXPERIENCE exp=(EXPERIENCE)candidate;
                        fw.write("1," + baseInfo + "," + exp.getSoNamKinhNghiem() + ","+exp.getKyNang() + ","+exp.getNoiLamViec()+"\n");
                    }
                else if (candidate instanceof FRESHER)
                    {
                        FRESHER fresher=(FRESHER)candidate;
                        fw.write("2," + baseInfo + "," + fresher.getNamTotNghiep() +","+fresher.getXepLoai()+ ","+fresher.getTruongTotNghiep()+"\n");
                    }
                else if (candidate instanceof INTERN)
                    {
                        INTERN intern=(INTERN)candidate;
                        fw.write("3," + baseInfo + "," + intern.getNamDuKienTN()+"," +intern.getNganhHoc()+"," + intern.getHocKy()+ "," + intern.getTruongTN()+"\n");
                    }
            }
            fw.write(infor);
            fw.close();
        }
        catch (IOException e) 
        {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }
    public void Nhap()
    {
        Scanner sc=new Scanner(System.in);
        char c='y';
        System.out.println("Nhap thong tin ung cu vien");
        while(c=='y')
        {
            CANDIDATE candidate;
            char type=' ';
            System.out.println("Nhap ky tu 'e' Experience, 'f' Fresher, 'i' Intern");
            type=sc.nextLine().toLowerCase().charAt(0);
            switch (type)
            {
                case 'e':                
                {
                    candidate=new EXPERIENCE();
                    break;
                }
                case 'f':              
                {
                    candidate=new FRESHER();
                    break;
                }
                case 'i':             
                {
                    candidate=new INTERN();
                    break;
                }
                default: 
                    System.out.println("Loai khong hop le. Vui long nhap lai!");
                    continue;
            }
            candidate.Nhap();
            this.LISTCANDIDATE.put(candidate.getCandidateCode(),candidate);
            System.out.println(" Da luu thong tin ung vien thanh cong!");
            System.out.println("Ban co muon nhap them ung vien khac? (y/n) ");
            String s=sc.nextLine().toLowerCase().trim();
            c=s.length() > 0 ? s.charAt(0):'n';
        }
    System.out.println("Da hoan thanh nhap thong tin ung vien!");
    }
    public void Xuat()
    {
        if (LISTCANDIDATE.isEmpty())
        {
            System.out.println("Danh sach rong!");
            return;
        }
        for(CANDIDATE candidate: this.LISTCANDIDATE.values() )
        candidate.Xuat();
    }
    public void Xoa(String CandidateCode)
    {
        CandidateCode = CandidateCode.trim().toUpperCase();
        this.LISTCANDIDATE.remove(CandidateCode);
    }
    public CANDIDATE Tim(String CandidateCode)
    {
        CandidateCode = CandidateCode.trim().toUpperCase();
        return LISTCANDIDATE.get(CandidateCode);
    }
}