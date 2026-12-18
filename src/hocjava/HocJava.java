/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hocjava;

/**
 *
 * @author admin
 */
public class HocJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SinhVien sv1=new SinhVien();
        SinhVien sv2 = new SinhVien();
        
        sv1.ht="An";
        sv1.t=20;
        sv1.d1=5;
        sv1.d2=4;
        sv1.d3=3;
        sv2.ht="Binh";
        sv2.t=20;
        sv2.d1=6;
        sv2.d2=7;
        sv2.d3=8;
        
        sv1.hienthi();
        sv2.hienthi();
    }
    
}
