import java.util.Scanner;
public class LISTCANDIDATE 
{     
    private  CANDIDATE [] list; 
    private  int Num; 
    private  Scanner SC; 
    
    public CANDIDATE[] getList() 
    { 
        return list; 
    } 
    
    public void setList(CANDIDATE[] list) 
    { 
        this.list = list; 
    } 
    
    public LISTCANDIDATE() 
    { 
        this.SC=new Scanner(System.in); 
    } 
    
    public LISTCANDIDATE(int Num) 
    { 
        this.Num = Num; 
        this.list=new CANDIDATE[Num];     
        this.SC=new Scanner(System.in); 
    } 
    
    public void Nhap() 
    { 
        System.out.println("Nhap so phan tu ung cu vien="); 
        this.Num=Integer.parseInt(this.SC.nextLine()); 
        this.list=new CANDIDATE[this.Num]; 
        char type; 
        for(int i=0;i<this.Num;i++)
        { 
            System.out.println("Nhap ky tu 'E' cho Expreience, 'F' cho Fresher, 'I' cho Intern"); 
            type=this.SC.nextLine().toUpperCase().charAt(0); 
            switch (type) 
            { 
                case 'E':                
                { 
                    CANDIDATE exp=new EXPERIENCE(); 
                    exp.Nhap(); 
                    this.list[i]=exp; 
                    break;
                }
                case 'F':             
                { 
                    CANDIDATE fresher=new FRESHER(); 
                    fresher.Nhap(); 
                    this.list[i]=fresher; 
                    break;
                }
                case 'I':               
                { 
                    CANDIDATE intern=new INTERN(); 
                    intern.Nhap(); 
                    this.list[i]=intern; 
                    break;
                }
                default:
                    System.out.println("Loai khong hop le! Nhap lai.");
                    i--; 
                    continue;
            } 
            this.list[i].Nhap();
        } 
    } 
    
    public void Xuat() 
    { 
        if (list == null || Num == 0) 
        {
            System.out.println("Danh sach rong, khong co ung vien!");
            return;
        }

        for (int i = 0; i < Num; i++) 
            {
            list[i].Xuat();
        }
    } 
    
    public CANDIDATE Tim(String CandidateCode) 
    { 
        if (list == null) return null;
        CandidateCode = CandidateCode.trim();
        for(int i = 0; i < Num; i++) 
        {         
            if(list[i].getCandidateCode().equalsIgnoreCase(CandidateCode)) 
                return list[i]; 
        } 
        return null; 
    } 
      
    public void Xoa(String CandidateCode) 
    { 
        if (list == null || Num == 0) 
        {
            System.out.println("Danh sach rong!");
            return;
        }
        CandidateCode = CandidateCode.trim();
        for (int i = 0; i < Num; i++) 
        { 
            if (list[i].getCandidateCode().equalsIgnoreCase(CandidateCode)) 
            { 
                for (int j = i; j < Num - 1; j++) 
                    list[j] = list[j + 1];
                list[Num - 1] = null;
                Num--;
                System.out.println("Da xoa ung vien co ma: " + CandidateCode);
                return;
            }
        }   
        System.out.println("Khong tim thay ung vien can xoa!");
    }  
}