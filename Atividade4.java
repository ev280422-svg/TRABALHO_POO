
package atividade4;


public class Atividade4 {

    
    public static void main(String[] args) {
       int [] A={40,20,10,50,70,9,3,1,7,5};
       double par=0;
       double impar=0;
       for(int i=0;i<A.length;i++){
           if(A[i] % 2 == 0){
               par++; 
           }else{
               impar++;      
           }
       }
        double percentualPar = (par * 100)/ 10;
        double percentualImpar = (impar * 100)/ 10;
        System.out.println("Percentual de pares: " + percentualPar);
       System.out.println("Percentual de impares: " + percentualImpar);
    }
    
}
