
package com.mycompany.Tugas3Soal1;

import java.util.Scanner;

public class Tugas3Soal3 {

    public static void main(String[] args) {

        Scanner myobj3= new Scanner(System.in);
        
        System.out.print("Masukan nilai n : ");
        int n = myobj3.nextInt();
        
        if (n<0){
            System.out.print("Nilai tidak boleh kurang dari 0!");
        }
        else if(n == 0){
            System.out.print("Nilai dari 0! = 1");
        }
        else{
            int faktor = 1;
            System.out.print(n + "!=");

            for (int i = n; i >= 1; i--) {
                faktor *= i;
                System.out.print(i);

                if (i > 1) {
                    System.out.print("*");
                }
            }

            System.out.println("=" + faktor);
        }
        
        myobj3.close();
    }
}

