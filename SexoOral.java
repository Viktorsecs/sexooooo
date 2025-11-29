/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication3;

import java.util.Arrays;

/**
 *
 * @author victo
 */
public class SexoOral {
    
    public static void tumtumsahur (int[] arre1, int[] arre2){
      System.out.println("sex");
     for (int i = 0; i<arre1.length; i++){
         int valor= arre1[i];
         int cont = 0;
        
         boolean sexting = false;
         for (int ya = 0; ya < i; ya++){
             if (arre1[ya]== valor){
                 sexting= true;
                 break;
             }
         } 
         if (sexting) continue;
         for (int j= 0; j < arre2.length; j++){
            if(valor == arre2[j]){
                cont++;
            }
            
    
            }
          if (cont > 0){
                    System.out.println(valor + " aparece " + cont + " veces en arre2");  }
          }
        
          }
           
    

    
    public static void main (String[] args){
        int[] arre1 = {1,1,2,2,3,3,4,4,5,6,7};
        int[] arre2 = {1,3,4,5,3};
        tumtumsahur (arre1, arre2);
    }
    
}
