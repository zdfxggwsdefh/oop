/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rolldice;

/**
 *
 * @author Camilo
 *
 */

import java.util.Random;
import java.util.Scanner;

public class RollDice {

   public static int[]
           lanzarDados(){
               Random rand = new Random();
               int dado1 = rand.nextInt(6) + 1;
               int dado2 = rand.nextInt(6) + 1;
               return new int[] {dado1, dado2};
               
           }
   
   public static void main(String[]args){
       try (Scanner scanner = new Scanner(System.in)){
       
       int vidas = 5;
       int lanzamiento = 0;
       int contador = 0;
               
       int lanzadaspares = 0;
       int lanzadasimpares = 0;
       int dadosiguales = 0;
       int totaldelanzamientos = 0;
       
       System.out.println("== Juego De Dados ==");
       System.out.println("Numero de vidas: "+ vidas);
       System.out.println("Presiona Enter para jugar");
       
       while (vidas > 0){
       
       scanner.nextLine();
       lanzamiento++;
       totaldelanzamientos++;
       
       System.out.println("\n----- L" + lanzamiento + " -----");
            
            int[] resultados = lanzarDados();
            int d1 = resultados[0];
            int d2 = resultados[1];
            
            System.out.println("Dado 1: " + d1);
            System.out.println("Dado 2: " + d2);
            
            int suma = d1 + d2;
            System.out.println("Suma: " + suma);



            if (d1 == d2) {
                dadosiguales++; 
                contador++;
                
                System.out.println("Dados iguales! (" + contador + " vez consecutiva)");
                
                if (d1 == 6) {
                    vidas++;
                    System.out.println("¡¡PAR DE SEIS!! Ganas una vida. Vidas: " + vidas);
                }
                
                if (contador == 3) {
                    System.out.println("\n ¡YOU WIN! Obtuviste 3 lanzamientos iguales consecutivos.");
                    break;
                }
              
                
            } else {
                contador = 0;
            }

            if (suma % 2 == 0) {
                lanzadaspares++;
                System.out.println("Suma PAR -> Continuas jugando.");
            } else {
                lanzadasimpares++;
                vidas--;
                System.out.println("Suma IMPAR -> Pierdes una vida. Vidas restantes: " + vidas);
                
                if (vidas == 0) {
                    System.out.println("\n GAME OVER. Te has quedado sin vidas.");
                    break;
                }
            }

            System.out.println("------------------------");
        }
       
        System.out.println("\n============= INFORME FINAL =============");
        System.out.println("Numero total de lanzamientos: " + totaldelanzamientos);
        System.out.println("Total de tiros con suma PAR: " + lanzadaspares);
        System.out.println("Total de tiros con suma IMPAR: " + lanzadasimpares);
        System.out.println("Total de tiros con dados IGUALES: " + dadosiguales);
        System.out.println("=========================================");
       }
        
    }
}
       
     
   
       
       
       
   
