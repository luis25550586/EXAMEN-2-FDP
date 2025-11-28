/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package examen_2_25550586;

import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class EXAMEN_2_25550586 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Scanner captu = new Scanner (System.in);
        int opcion;
        do{
            System.out.println("Numeros primos: ");
            System.out.println("1. Numero primo:");
            System.out.println("2. Numero no primos ");
            System.out.println("3. terminar");
            opcion = captu.nextInt();
            switch(opcion){
                case 1:
                    System.out.println("Numeros primos<");
                    Numprimos();
                    break;
                case 2:
                    System.out.println("Numeros no primos<");
                    Numnprimos();
                    break;
                    
            }
        }while(opcion != 3);
    }
    public static void Numprimos(){
        Scanner captu = new Scanner (System.in);
        int numero;
        System.out.println("Dame un numero: ");
        numero = captu.nextInt();
         for(int i = 2; i <= numero;i++){
           int residuo = numero % i;
          if (residuo != 0) 
             for(int j = 1;j <= i;j++){
          System.out.print("*");         
            }
            System.out.println("");
               }              
   }
    public static void Numnprimos(){
        Scanner captu = new Scanner (System.in);
        int numero;
        System.out.println("Dame un numero: ");
        numero = captu.nextInt();
        for(int i = 2; i <= numero;i++){
            int residuo = numero % i;
          if (residuo == 0)     
            for(int j = 1;j <= i;j++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
}
            
               
           
    


    

