
package atividade2;

import java.util.Arrays;


public class Atividade2 {

    public static void main(String[] args) {
       int [] A={89,3,45,6,7,9,2,31,43};
        int [] B={57,21,20,28,31,34,48,55,73,80};
        int [] C;
         
        C= new int[10];
        for(int i=0;i<A.length;i++){
            C[i]=A[i] +B[i];
            }  
         System.out.println(Arrays.toString(A));
            System.out.println(Arrays.toString(B));
            System.out.println(Arrays.toString(C));
                }
            
       
        } 
     
        

