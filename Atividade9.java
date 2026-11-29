/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade9;


import java.util.Random;




public class Atividade9 {

    
    public static void main(String[] args) {
        int [][] M= new int [4][4];
        Random tiv = new Random();
        int maior=M[0][0];
        int linhaM=0;
        int colunaM=0;
         for(int i=0;i<4;i++){
          for(int j=0;j<4;j++){
              int Matriz = tiv.nextInt(10);
              M[i][j]=Matriz;
               }     
            }
         System.out.println("Matriz 4x4: ");
         for(int i=0;i<4;i++){
          for(int j=0;j<4;j++){
              System.out.println(M[i][j]);  
          }
        }
        for(int i=0;i<4;i++){
          for(int j=0;j<4;j++){
           if(M[i][j]>maior){
               maior=M[i][j];
               linhaM=i;
               colunaM=j;
           }   
        } 
    }
        System.out.println("Maior numero: "+maior);
        System.out.println("Posição:\n linha: "+(linhaM+1)+"\ncoluna: "+(colunaM+1));
}         
}   
    

