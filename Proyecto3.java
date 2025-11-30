/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication3;

/**
 *
 * @author victor
 */
public class Proyecto3 {
    
    static public int prostata (int[] sex){
          int puta = 0;
          for (int i = 0; i < sex.length; i++){
          
              for(int cont = 1; cont <=10; cont++){
                 puta = 8 * cont;
                     
                  System.out.println(cont + puta);   
         }
            break; 
          }
                 
      
  return puta;    
    }  
     public static void main (String[] args){
        int[] sex = {1,2,3,4,5,6,7,8,9,10};
        prostata(sex);
        
    
}

}