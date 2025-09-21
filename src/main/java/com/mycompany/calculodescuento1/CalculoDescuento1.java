/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculodescuento1;


//metodo que retorna el monto total por el valor del porcentaje a determinar
public class CalculoDescuento1 {

public static double calcularDescuento (double montoTotal, double porcentajeDescuento){
return montoTotal * (porcentajeDescuento/100);

}

// metodo sobrecargado que calcula el 10% de descuento al monto total

public static double calcularDescuento(double montoTotal){

return montoTotal * 0.10;
}
    
    public static void main(String[] args) {
        
        
    double monto1= 1870.50; // monto total
    
     // llamada del metodo para el primer descuento
    double descuento1 = calcularDescuento (monto1,20);  // descuento del 20%
    double total1=  monto1 - descuento1;
    
        System.out.println("Valor total $ " + monto1 +" dolares");
        System.out.println("Valor a descontar si aplicamos un 20% de descuento: " + descuento1 + " dolares");
        System.out.println("Valor total con un 20% de descuento es de $ " + total1 + " dolares");
        
   
       
     
    // llamada del metodo sobrecargado con un valor del 10 % de descuento
        
    double descuento2 = calcularDescuento (monto1);
    double total2 = monto1 - descuento2;
    
     
     System.out.println("Valor a descontar si aplicamos un 10% de descuento: " + descuento2 + " dolares");
     System.out.println("Valor total con un 10% de descuento es de $ " + total2 + " dolares");
        
           
        
    }
    
    
}
