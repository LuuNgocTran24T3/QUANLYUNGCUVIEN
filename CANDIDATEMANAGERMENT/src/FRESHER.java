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
    public FRESHER(int NamTotNghiep, String XepLoai, String TruongTotNghiep, String CandidateCode, String HoTen, Date NgaySinh, String DiaChi, String QueQuan, String SoDienThoai, String Email) 
    {
        super(CandidateCode, HoTen, NgaySinh, DiaChi, QueQuan, SoDienThoai, Email);
        this.NamTotNghiep = NamTotNghiep;
        this.XepLoai = XepLoai;
        this.TruongTotNghiep = TruongTotNghiep;
    }
    @Override
    public void Nhap() 
    {
        super.Nhap();
        System.out.println("nhap thong tin chung cua lop con Fresher");
        boolean valid = false;
        while(!valid) 
        {
            try 
            {
                System.out.println("Nhap nam tot nghiep:");
                this.NamTotNghiep=Integer.parseInt(super.sc.nextLine());
                if(this.NamTotNghiep >= 1900 && this.NamTotNghiep <= 2100)
                    valid = true;
                else
                    System.out.println("Nam tot nghiep khong hop le!");
            } 
            catch(NumberFormatException e) 
            {
                System.out.println("Vui long nhap so nguyen hop le!");
            }
        }
        System.out.println("Nhap Xep loai:");
        this.XepLoai=super.sc.nextLine();
        System.out.println("Nhap truong tot nghiep:");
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