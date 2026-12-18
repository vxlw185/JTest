/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocjava;

/**
 *
 * @author admin
 */
public class SinhVien {
    String ht;
    int t;
    double d1,d2,d3;
    public void hienthi(){
        System.out.println("Ho ten: "+ht);
        System.out.println("Tuoi: "+t);
        System.out.println("Diem 1: "+d1);
        System.out.println("Diem 2: "+d2);
        System.out.println("Diem 3: "+d3);
        System.out.println("Diem trung binh: "+dtb());
        this.xl();
    }
    public double dtb(){
        return (d1+d2+d3)/3;
    }
    public void xl(){
        if(dtb()<3) System.out.println("Hoc luc: Yeu");
        if(dtb()>=3&&dtb()<6) System.out.println("Hoc luc: Trung Binh");
        if(dtb()>=6&&dtb()<8) System.out.println("Hoc luc: Kha");
        if(dtb()>=8) System.out.println("Hoc luc: Gioi");
    }
}
