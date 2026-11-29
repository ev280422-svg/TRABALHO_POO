/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade8;

import java.util.Scanner;


public class Atividade8 {

    
    public static void main(String[] args) {
       Scanner ti=new Scanner(System.in);
        double [][] A= new double [2][5];
         for(int i=0;i<2;i++){
              System.out.println("Digite o valor da " +(i+1)+ "º linha: ");
            for(int j=0;j<5;j++){
                System.out.println("Digite o valor da " +(j+1)+"º coluna: ");
            double ma=ti.nextDouble();
            A[i][j]=ma;
         }   
    }
         System.out.println("Valores armazenados:");
     for(int i=0;i<2;i++){
         System.out.println("Linha " +(i+1)+ " :");
       for(int j=0;j<5;j++){
           
           System.out.println(A[i][j]);
       }
         System.out.println();
     }   
    }  
}
