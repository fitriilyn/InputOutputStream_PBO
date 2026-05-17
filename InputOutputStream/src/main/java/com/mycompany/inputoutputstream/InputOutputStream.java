/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.inputoutputstream;
import java.io.*;
/**
 *
 * @author hp
 */
public class InputOutputStream {

    public static void main(String[] kri)  throws IOException {
        BufferedReader kr = new BufferedReader(new InputStreamReader (System.in));
        FileInputStream fi = new FileInputStream("Baju.txt");
        DataInputStream dit = new DataInputStream(fi);
        //output
        System.out.println("Merk Baju: " + dit.readUTF());
        System.out.println("Warna Baju: " + dit.readUTF());
        System.out.println("Jumlah Baju: " + dit.readInt());
        System.out.println("Harga Baju: " + dit.readDouble());
        
        
    }
}
