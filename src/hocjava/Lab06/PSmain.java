/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package hocjava.Lab06;
import java.util.Scanner;
/**
 *
 * @author admin
 */
public class PSmain {

    static boolean kiemTraDuLieu(String soLuong, String donGia) {
        return !soLuong.trim().isEmpty()&&!donGia.trim().isEmpty();
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        
        int n=5;
        String sl,dg="6";
        System.out.println(kiemTraDuLieu("   5 ","5 "));
        if (kiemTraDuLieu(" ","2")) {
            dg.isEmpty();
        }
        /*int n;
        Scanner sc = new Scanner(System.in);
        do{
            System.out.print("Nhap so luong phan so: ");
            n=sc.nextInt();
            if(n<=0){
                System.out.println("n phai lon hon 0");
            }
        }while(n<=0);
        
        PS[] ds=new PS[n];
        for(int i=0;i<ds.length;i++){
            ds[i]=new PS();
            System.out.println("Nhap phan so thu "+(i+1)+":");
            ds[i].nhap(sc);
        }
        System.out.println("Day phan so ban dau:");
        for(int i=0;i<ds.length;i++){
            ds[i].xuat();
        }
        System.out.println("Day phan so toi gian:");
        for(int i=0;i<ds.length;i++){
            ds[i].bantoigian().xuat();
        }
        sc.close();*/
        PS a=new PS();
        PS b=new PS(1,1);
        PS c=a;
        PS d=new PS(b);
        /*
        a.cong(b).xuat();
        a.cong(3).xuat();
        a.cong(3,1).xuat();
        
        a.tru(b).xuat();
        a.tru(3,1).xuat();
        a.tru(3).xuat();
        
        a.nhan(b).xuat();
        a.nhan(3,1).xuat();
        a.nhan(3).xuat();
        
        a.chia(b).xuat();
        a.chia(3).xuat();
        a.chia(4,0).xuat();
        a.xuat();*/
        System.out.println(PS.dem);
    }
}
