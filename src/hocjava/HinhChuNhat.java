/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hocjava;

/**
 *
 * @author admin
 */
public class HinhChuNhat {
    private double chieuDai,chieuRong;
    public HinhChuNhat(){
        this(1,1);
    }
    public HinhChuNhat(double canh){
        this(canh,canh);
    }
    public HinhChuNhat(double chieuDai,double chieuRong){
        if(chieuDai<=0){
            this.chieuDai=1;
        }
        else this.chieuDai=chieuDai;
        if(chieuRong<=0){
            this.chieuRong=1;
        }
        else this.chieuRong=chieuRong;
            
    }
    public HinhChuNhat(HinhChuNhat h){
        this(h.chieuDai,h.chieuRong);
    }
    public double getChieuDai(){
        return chieuDai;
    }
    public double getChieuRong(){
        return chieuRong;
    }
    public void setChieuDai(double chieuDai){
        if(chieuDai>0) this.chieuDai=chieuDai;
    }
    public void setChieuRong(double chieuRong){
        if(chieuRong>0) this.chieuRong=chieuRong;
    }
    public double tinhDienTich(){
        return this.chieuDai*chieuRong;
    }
    public double tinhChuVi(){
        return (chieuDai+this.chieuRong)*2;
    }
}
