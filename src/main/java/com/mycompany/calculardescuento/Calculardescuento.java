/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculardescuento;

/**
 *
 * @author INSPIRON 15
 */
public class Calculardescuento {
   
    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * porcentajeDescuento / 100.0;
    }
    public static double calcularDescuento(double montoTotal) {
        return calcularDescuento(montoTotal, 10.0);
    }

    public static void main(String[] args) {
        double monto1 = 25.0;
        double monto2 = 40.0;

        double descuento1 = calcularDescuento(monto1);
        double totalPagar1 = monto1 - descuento1;

        System.out.println("Compra 1:");
        System.out.println("Monto total: $" + monto1);
        System.out.println("Descuento aplicado (10% por defecto): $" + descuento1);
        System.out.println("Monto final a pagar: $" + totalPagar1);
        System.out.println();

        double porcentajeDescuento2 = 15.0;
        double descuento2 = calcularDescuento(monto2, porcentajeDescuento2);
        double totalPagar2 = monto2 - descuento2;

        System.out.println("Compra 2:");
        System.out.println("Monto total: $" + monto2);
        System.out.println("Descuento aplicado (" + porcentajeDescuento2 + "%): $" + descuento2);
        System.out.println("Monto final a pagar: $" + totalPagar2);
    }
}

