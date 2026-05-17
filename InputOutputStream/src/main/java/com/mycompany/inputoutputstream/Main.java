/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inputoutputstream;
import java.io.*;
/**
 *
 * @author hp
 */
public class Main {
    public static void main (String[] args) throws IOException {
        BufferedReader k = new BufferedReader (new InputStreamReader(System.in));
        //mengakses file output sistem dan membuat file Baju.txt
        FileOutputStream f = new FileOutputStream("Baju.txt");
        DataOutputStream di = new DataOutputStream(f);
        //input
        System.out.print("Masukkan merk baju: ");
        String merk = k.readLine();
        di.writeUTF(merk);
        System.out.print("Masukkan warna baju: ");
        String warna=k.readLine();
        di.writeUTF(warna);
        System.out.print("Masukkan jumlah baju: ");
        int jum = Integer.parseInt (k.readLine());
        di.writeInt(jum);
        System.out.print("Masukkan harga baju: ");
        Double hrg = Double.parseDouble (k.readLine());
        di.writeDouble(hrg);
        di.close();
        System.out.print("Data telah disimpan di Baju.txt");
        
        
    }
}
