/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Lab Informatika
 */
public class MainApp {
import java.util.List;
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        public void insert (karyawan karyawan);
            public void Delete (karyawan karyawan);  
              public void Clear(karyawan karyawan);
                public void Update(karyawan karyawan);
    }
    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;



public class Karyawan {
   private int id;
   private String nama;
   private String posisi;
   private double kontribusi;
   private double kedisiplinan;
   private double kerjasama;
   private double nilai_akhir;
   private String status;
    public Karyawan(){}
     public Karyawan(String nama, double kontribusi, double kedisiplinan, double kerjasama ){
     this.nama = nama;
     this.kontribusi = kontribusi;
     this.kedisiplinan = kedisiplinan;
     this.kerjasama = kerjasama;
     this.hitungNilai();} public void hitungNilai() {
     this.nilai_akhir = (this.kontribusi * 30)+ (this.kedisiplinan * 30) +(this.kerjasama * 30);
     }
     public int getid() {return id;}
     public void setid(int id) {this.id = id;}
     public String getnama() {return nama;}
     public void setnama(String nama) {this.nama = nama;}
     public double getkedisiplinan() {return kedisiplinan;}
     public void setkedisiplinan( double kedisiplinan){
     this.kedisiplinan = kedisiplinan;
     hitungNilai();
     }
     public double getkontribusi() {return kontribusi;}
     public void setkontribusi(double kontribusi){
      this.kontribusi = kontribusi;
      hitungNilai();
     }
     public double getkerjasama() {return kerjasama;}
     public void setkerjasama(double kerjasama){
      this.kerjasama = kerjasama;
      hitungNilai();
}
}
  public double getkerjasama() {return kerjasama;}
     public void setkerjasama(double kerjasama){
      this.kerjasama = kerjasama;
      hitungNilai();
}
}
