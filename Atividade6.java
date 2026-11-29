/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade6;

import java.util.Scanner;


public class Atividade6 {

    
    public static void main(String[] args) {
        Scanner it= new Scanner(System.in);
       int [] A=new int[6];
       int [] B=new int[6];
       
       for(int i=0;i<6;i++){
           System.out.println("Digite o "+ (i + 1)+ " numero: ");
           int vA=it.nextInt();
           A[i]=vA;
           if(A[i] % 2 == 0){
             B[i]= 1;
           }else{
              B[i]=0;  
           }
           System.out.println(B[i]);
       }
    }
    
}
