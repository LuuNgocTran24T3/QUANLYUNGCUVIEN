import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
public class PROFILE 
{
    private String HoTen;
    private Date NgaySinh;
    private String DiaChi;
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
    public String getDiaChi() 
    {
        return DiaChi;
    }
    public void setDiaChi(String DiaChi) 
    {
        this.DiaChi = DiaChi;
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
    public PROFILE(String CandidateCode, String HoTen, Date NgaySinh, String DiaChi, String QueQuan, String SoDienThoai, String Email) 
    {
        this.HoTen = HoTen;
        this.NgaySinh = NgaySinh;
        this.DiaChi = DiaChi;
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
        System.out.println("Nhap Ho ten:");
        this.HoTen=this.SC.nextLine();
        SimpleDateFormat d=new SimpleDateFormat("dd/MM/yyyy");
        d.setLenient(false); 
        boolean validDate = false;
        while(!validDate) 
        {
            try 
            {
            System.out.println("Nhap ngay sinh (dd/MM/yyyy):");
                this.NgaySinh = d.parse(this.SC.nextLine());
                validDate = true;
            } 
            catch (Exception e) 
            {
                System.out.println("Loi: Ngay sinh phai dung dinh dang dd/MM/yyyy! Vui long nhap lai.");
            }
        }
        System.out.println("Nhap Dia chi:");
        this.DiaChi=this.SC.nextLine();
        System.out.println("Nhap Que quan:");
        this.QueQuan=this.SC.nextLine();
        boolean validPhone = false;
            while(!validPhone) 
            {
                System.out.println("Nhap So dien thoai:");
                this.SoDienThoai=this.SC.nextLine();
                if(this.SoDienThoai.matches("\\d{10,11}")) 
                validPhone = true;
                else 
                    System.out.println("So dien thoai khong hop le! Vui long nhap 10-11 chu so.");
            }
        boolean validEmail = false;
            while(!validEmail) 
            {
                System.out.println("Nhap Email:");
                this.Email=this.SC.nextLine();
                if(this.Email.matches("^[A-Za-z0-9+_.-]+@(.+)$"))
                    validEmail = true;
                else 
                    System.out.println("Email khong hop le! Vui long nhap lai.");           
            }
    }
    public void Xuat()
    {
        System.out.println("Ho ten:" + HoTen);
        SimpleDateFormat d=new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Ngay sinh=" + d.format(this.NgaySinh));
        System.out.println("Dia chi:" + DiaChi);
        System.out.println("Que quan:" + QueQuan);
        System.out.println("So dien thoai:" + SoDienThoai);
        System.out.println("Email:" + Email);
    }
}