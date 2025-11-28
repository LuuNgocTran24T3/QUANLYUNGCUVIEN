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
        for(int i=0;i<this.list.length;i++)
        { 
           System.out.println("Nhap ky tu 'E' cho Expreience, 'F' cho Fresher, 'I' cho Intern"); 
           type=this.SC.nextLine().toUpperCase().charAt(0); 
            switch (type) 
            { 
                case 'E' ->                 
                { 
                    CANDIDATE exp=new EXPERIENCE(); 
                    exp.Nhap(); 
                    this.list[i]=exp; 
                }
                case 'F' ->                 
                { 
                    CANDIDATE fresher=new FRESHER(); 
                    fresher.Nhap(); 
                    this.list[i]=fresher; 
                }
                case 'I' ->                 
                { 
                    CANDIDATE intern=new INTERN(); 
                    intern.Nhap(); 
                    this.list[i]=intern; 
                }
                default -> throw new AssertionError(); 
            } 
        } 
    } 
    
    public void Xuat() 
    { 
        for(CANDIDATE candiate : list) 
        { 
            candiate.Xuat(); 
        } 
    } 
    
    public CANDIDATE Tim(String ma) 
    { 
        for(CANDIDATE candiate : list) 
        {         
            if(candiate.getMa().equals(ma)) 
                return  candiate; 
        } 
        return  null; 
    } 
      
    public void Xoa(String ma) 
    { 
        for(int i=0;i<list.length;i++) 
            if(this.list[i].getMa().equals(ma)) 
            { 
                for(int j=i;j<this.list.length-1;j++) 
                    this.list[j]=this.list[j+1]; 
            }
        this.list[this.list.length-1]=null; 
        this.Num--; 
     }   
}