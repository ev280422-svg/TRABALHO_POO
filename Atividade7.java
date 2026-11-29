/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade7;

import java.util.Scanner;


public class Atividade7 {

    
    public static void main(String[] args) {
         Scanner ei= new Scanner(System.in);
       int [] A=new int[10];
       for (int i=0;i<A.length;i++) {
            System.out.print("Digite o " +(i+1)+ "º numero: ");
            A[i] = ei.nextInt();
    }
        System.out.println("Original: ");
        for (int i=0;i<A.length;i++){
            System.out.println(A[i] + "");
        }
        for (int i=0;i<A.length;i++){
            int aux =A[i];
            int j=i-1;
            while(j>=0 && A[j]< aux){
              A[j+1]=A[j];
              j--;
            }
            A[j+1]=aux;
        }
         
        System.out.println("Crescente: ");
        for (int i=0;i<A.length;i++){
            System.out.println(A[i] + "");
        }
    }
}
