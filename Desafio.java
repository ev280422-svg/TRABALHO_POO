/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package desafio;

import java.util.Scanner;


public class Desafio {

    
    public static void main(String[] args) {
        int [][] D= new int [3][3];
        char [][] tabuleiro = new char[3][3];
        Scanner ti=new Scanner(System.in);
         for(int i=0;i<3;i++){
             for(int j=0;j<3;j++){
              tabuleiro[i][j]=' '; 
             }
         }
         for(int i=0;i<3;i++){
           for(int j=0;j<3;j++){
               System.out.print(tabuleiro[i][j]+ " | ");
           } 
             System.out.println();
         }
         int jogadas = 0;
         int jogador = 1;
         boolean venceu = false;
         while(!venceu){
             System.out.println("jogador " +jogador);
             System.out.println("Digite a linha: ");
             int linha = ti.nextInt()-1;
             System.out.println("Digite a coluna: ");
             int coluna = ti.nextInt()-1;
             if(linha >= 0 && linha < 3&& coluna >= 0 && coluna <3){
             if(tabuleiro[linha][coluna]==' '){
                 if(jogador == 1){
                  tabuleiro[linha][coluna]='X';   
                 }else{
                    tabuleiro[linha][coluna]='O';  
                 }
                 jogadas++;
                 
                 if(tabuleiro[linha][0]== tabuleiro[linha][1]&&
                         tabuleiro[linha][1]==tabuleiro[linha][2] &&
                         tabuleiro[linha][0]!=' '){
                     venceu=true;
                 }
          if(tabuleiro[0][coluna]== tabuleiro[1][coluna] &&
             tabuleiro[1][coluna]== tabuleiro[2][coluna] &&
             tabuleiro[0][coluna]!=' '){
                     venceu=true;
                 }
          if(tabuleiro[1][1]!=' ' &&
                  ((tabuleiro[0][0]== tabuleiro[1][1] && tabuleiro[1][1] == tabuleiro[2][2]) 
                  ||
                  (tabuleiro[0][2]== tabuleiro[1][1] && tabuleiro[1][1] == tabuleiro[2][0]))){
               venceu=true;  
             }
          if(venceu){
              System.out.println("jogador " +jogador+ " venceu");
          }else if(jogadas == 9){
              System.out.println("Deu velha");
              venceu = true;
          }
                  jogador= 3-jogador;
             }else{
                 System.out.println("Posição ocupada");
             }
             }else{
                     System.out.println("Linha ou coluna invalida");
                     } 
             
             for(int i=0;i<3;i++){
           for(int j=0;j<3;j++){
               System.out.print(tabuleiro[i][j]+ " | ");
           } 
             System.out.println();
         }
          
    }
  } 
}
