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
    public INTERN(int NamDuKienTN, String NganhHoc, String HocKy, String TruongTN, String CandidateCode, String HoTen, Date NgaySinh, String DiaChi, String QueQuan, String SoDienThoai, String Email) 
    {
        super(CandidateCode, HoTen, NgaySinh, DiaChi, QueQuan, SoDienThoai, Email);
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
        boolean valid = false;
        while(!valid) 
        {
            try 
            {
                System.out.println("Nhap nam du kien tot nghiep:");
                this.NamDuKienTN=Integer.parseInt(super.sc.nextLine());
                if(this.NamDuKienTN >= 2024 && this.NamDuKienTN <= 2100)
                    valid = true;
                else 
                    System.out.println("Nam du kien tot nghiep khong hop le!");    
            } 
            catch(NumberFormatException e) 
            {
                System.out.println("Vui long nhap so nguyen hop le!");
            }
        }
        System.out.println("Nhap Nganh hoc:");
        this.NganhHoc=super.sc.nextLine();
        System.out.println("Nhap hoc ky:");
        this.HocKy=super.sc.nextLine();
        System.out.println("Nhap truong tot nghiep:");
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