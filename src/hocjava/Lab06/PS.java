/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocjava.Lab06;
import java.util.Scanner;
/**
 *
 * @author admin
 */
public class PS {
    private int tu,mau=1;
    public static int dem=0;
    public PS(){
        this(0,1);
        dem++;
    }
    public PS(int tu,int mau){
        this.tu=tu;
        if(mau!=0){
            this.mau=mau;
        }
        dem++;
    }
    public PS(PS p){
        this(p.tu,p.mau);
    }
    public int gettu(){
        return tu;
    }
    public int getmau(){
        return mau;
    }
    public void settu(int tu){
        this.tu=tu;
    }
    public void setmau(int mau){
        if(mau!=0){
            this.mau=mau;
        }
    }
    private int UCLN(int a,int b){
        a = Math.abs(a);
        b = Math.abs(b);
        while(b != 0){
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }
    public int timUCLN(){
        return UCLN(tu,mau);
    }
    public boolean latoigian(){
        return UCLN(tu,mau)==1;
    }
    public void toigian(){
        int u=UCLN(tu,mau);
        tu=tu/u;
        mau=mau/u;
        if(mau<0){
            tu=-tu;
            mau=-mau;
        }
    }
    public PS bantoigian(){
        PS p =new PS(this);
        p.toigian();
        return p;
    }
    public void nhap(Scanner sc){
        System.out.print("Nhap tu so: ");
        tu =sc.nextInt();
        do{
            System.out.print("Nhap mau so: ");
            mau=sc.nextInt();
            if(mau==0){
                System.out.println("Mau so khong duoc bang 0!");
            }
        } while(mau==0); 
    }
    public void xuat(){
        System.out.println(tu+"/"+mau);
    }
    public PS cong(PS p){
        return new PS(this.tu*p.mau+this.mau*p.tu,this.mau*p.mau);
    }
    public PS tru(PS p){
        return new PS(this.tu*p.mau-this.mau*p.tu,this.mau*p.mau);
    }
    public PS nhan(PS p){
        return new PS(this.tu*p.tu,this.mau*p.mau);
    }
    public PS chia(PS p){
        if(p.tu!=0){
            return new PS(this.tu*p.mau,this.mau*p.tu);
        }
        else return null;
    }
    public PS cong(int n){
        return cong(new PS(n,1));
    }
    public PS cong(int tu,int mau){
        if(mau!=0){
            return cong(new PS(tu,mau));
        }
        else return null;
    }
    public PS tru(int n){
        return tru(new PS(n,1));
    }
    public PS tru(int tu,int mau){
        if(mau!=0){
            return tru(new PS(tu,mau));
        }
        else return null;
    }
    public PS nhan(int n){
        return nhan(new PS(n,1));
    }

    public PS nhan(int tu,int mau){
        if(mau!=0){
            return nhan(new PS(tu,mau));
        }
        else return null;
    }

    public PS chia(int n){
        if(n!=0){
            return chia(new PS(n,1));
        }
        else return null;
    }

    public PS chia(int tu,int mau){
        return chia(new PS(tu,mau));
    }
}
