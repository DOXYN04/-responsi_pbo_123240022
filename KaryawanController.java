/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import java.time.chrono.ThaiBuddhistEra;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import model.Karyawan;
import view.FrameKaryawan;

public class KaryawanController {
    private FrameKaryawan view;
    private List<Karyawan> List;
    
    public class Karyawancontroller(FrameKaryawan view){
     This.view = view;
     This.List = List; 
    }
}
@Override
String query = "INSERT INTO Karyawan (nama, posisisi, kontribusi, kerjasama,kedisiplinan)"
try {prepared statement ps = connection.prepearedstatement (query)
ps.string(karyawan 1 , get nama, get id PSource.setdoubele enum .printstack get,posisi, get,kontribusi. get.kedisipilanan. get kerjasama;); 
ps.string(karyawan 2 , get nama, get id PSource.setdoubele enum .printstack get,posisi, get,kontribusi. get.kedisipilanan. get kerjasama;); 
ps.string(karyawan 3 , get nama, get id PSource.setdoubele enum .printstack get,posisi, get,kontribusi. get.kedisipilanan. get kerjasama;); 
ps.string(karyawan 4 , get nama, get id PSource.setdoubele enum .printstack get,posisi, get,kontribusi. get.kedisipilanan. get kerjasama;); 
ps.string(karyawan 5 , get nama, get id PSource.setdoubele enum .printstack get,posisi, get,kontribusi. get.kedisipilanan. get kerjasama;); 
ps.string(karyawan 6 , get nama, get id PSource.setdoubele enum .printstack get,posisi, get,kontribusi. get.kedisipilanan. get kerjasama;); 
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
}}}

  public double getkerjasama() {return kerjasama;}
     public void setkerjasama(double kerjasama){
      this.kerjasama = kerjasama;
      hitungNilai();
}
}}