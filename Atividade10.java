/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade10;

import java.util.Scanner;




public class Atividade10 {

    
    public static void main(String[] args) {
        int [][] M= new int [3][3];
        Scanner ie=new Scanner(System.in);
        int par=0;
       int impar=0;
        
        for(int i=0;i<3;i++){
            System.out.println("Digite o valor da " +(i+1)+ " º linha: ");
            for(int j=0;j<3;j++){
                System.out.println("Digite o valor da " +(j+1)+ " º coluna: ");
               int Mat=ie.nextInt();
               M[i][j]=Mat;
            }
        } 
         for(int i=0;i<3;i++){
           for(int j=0;j<3;j++){
             if(M[i][j] % 2 == 0){
               par++; 
           }else{
               impar++;      
           }
       }
    }
         System.out.println("Digite os valores: ");
         for(int i=0;i<3;i++){
          for(int j=0;j<3;j++){
              System.out.println(M[i][j]);
           }
             System.out.println();
         }
         System.out.println("Quantidade de pares: "+par);
         System.out.println("Quantidade de impares: "+impar);
      }
    
    }

