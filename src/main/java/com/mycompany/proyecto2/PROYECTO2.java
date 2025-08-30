

package com.mycompany.proyecto2;

public class PROYECTO2 {

    public static void main(String[] args) {
        
    
         int[][]matriz = {
             {7,9,8},
             {3,1,6},
             {8,5,0}
         };
         //Implementa una función que realice una búsqueda en la matriz para encontrar un valor específico que definas.
        
        int buscar=6;
        int[] pos=busqueda(matriz, buscar);
        
        if (pos[0]!=-1){
            System.out.println("valor encontado");
            System.out.println(" Fila:"+pos[0]+", Columna"+pos[1]);
        } else
            System.out.println("valoe no encontrado");
        
        }
     // Muestra un mensaje que indique si el valor se encontró o no, y muestra su posición en la matriz si se encontró.
    
    //Si encuebtra el valor de la  matriz de va a devolver la fila y la columna en la que se encuentra.
    //caso contrario me
    
     static int[] busqueda (int[][] matriz,int valor){
       for (int i = 0; i < matriz.length; i++) {
           for (int j = 0; j < matriz[i].length; j++) { 
               if(matriz[i][j]==valor) { 
                  return new int[]{i,j};
               }
            }

       }
       
       return new int[]{-1,-1};
               }
           }

       
       
     
    

