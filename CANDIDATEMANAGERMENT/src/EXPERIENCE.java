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
    public EXPERIENCE(int SoNamKinhNghiem, String kyNang, String NoiLamViec, String CandidateCode,String HoTen, Date NgaySinh, String DiaChi, String QueQuan, String SoDienThoai, String Email)
    {
        super(CandidateCode, HoTen, NgaySinh, DiaChi, QueQuan, SoDienThoai, Email);
        this.SoNamKinhNghiem = SoNamKinhNghiem;
        this.kyNang = kyNang;
        this.NoiLamViec = NoiLamViec;
    }
    @Override
    public void Nhap()
    {
        super.Nhap();
        System.out.println("Nhap thong tin chung cua lop con Experience");
        boolean valid = false;
        while(!valid) 
        {
            try 
            {
                System.out.println("Nhap so nam kinh nghiem:");
                this.SoNamKinhNghiem=Integer.parseInt(super.sc.nextLine());
                if(this.SoNamKinhNghiem >= 0) 
                    valid = true;
                else 
                    System.out.println("So nam kinh nghiem phai >= 0!");
            } 
            catch(NumberFormatException e) 
            {
                System.out.println("Vui long nhap so nguyen hop le!");
            }
        }
        System.out.println("Nhap ky nang:");
        this.kyNang=super.sc.nextLine();
        System.out.println("Nhap noi lam viec:");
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