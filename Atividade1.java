
package atividade1;

import java.util.Arrays;


public class Atividade1 {


    public static void main(String[] args) {
        int [] A={89,3,45,6,7,9,2,31,43};
        int [] B;
        B= new int[10];
        for(int i=0;i<A.length;i++){
            for(int j=0;j<B.length;j++){
                B[j]= j * A[i];
        } 
     }
        System.out.println(Arrays.toString(A));
            System.out.println(Arrays.toString(B));
    }
    
}
