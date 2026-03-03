
package com.mycompany.Tugas3Soal1;

import java.util.Scanner;

public class Tugas3Soal1 {

    public static void main(String[] args) {

        Scanner myobj= new Scanner(System.in);
        
        System.out.print("Masukan nilai n : ");
        int n = myobj.nextInt();
        
        System.out.print("Urutan Nilai dari 1 - " + n + " = ");
        
        for (int i = 1; i <= n; i++){
            System.out.print(i + " ");
        }
        
        myobj.close();
    }
}
