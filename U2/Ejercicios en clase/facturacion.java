/* una pequeña tienda desea procesar las ventas durante el dia, para ello se debe realizar lo siguiente,  
para cada venta se debe solicitar  código de la venta, nombre del cliente, el nombre del producto vendido, 
cantidad unitaria, precio unitario, precio total. Cabe señalar que pueden 
ser varios productos el ingreso de las venta finalizara cuando se introduzca la palabrea fin,
el sistema calculara, el total de la venta, 2. el total de las ventas del dia, 
3. cuantas ventas se procesaron y 4. Mostrar todas las ventas al finalizar el programa*/

import java.util.Scanner;

public class facturacion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // DECLARAMOS VARIABLES DE ENTRADA
        String codigo;
        String nombre_cliente;
        String nombre_producto;
        float cant_unitaria;
        float precio_unitario;
        float precio_total;

        // DECLARACION DE ACUMULADORES Y CONTADORES
        float total_venta;
        float total_ventas_dia = 0;
        int contador_ventas = 0;
        String historial_ventas = "";

        System.out.println(" SISTEMA DE FACTURACIÓN DIARIA ");

        // PROCESAR VENTAS DEL DÍA
        while (true) {
            System.out.print("\nIngrese el código de la venta o escriba 'fin' para terminar el día: ");
            codigo = sc.nextLine();

            if (codigo.equalsIgnoreCase("fin")) {
                break;
            }

            System.out.print("Ingrese el nombre del cliente: ");
            nombre_cliente = sc.nextLine();

            total_venta = 0;
            contador_ventas++;
            historial_ventas += "Venta #" + contador_ventas + " | Código: " + codigo + " | Cliente: " + nombre_cliente + "\n";
            historial_ventas += "Productos:\n";

            // INGRESAR  VARIOS PRODUCTOS POR VENTA
            while (true) {
                System.out.print(" Nombre del producto (o escriba 'fin' para cerrar esta venta): ");
                nombre_producto = sc.nextLine();

                if (nombre_producto.equalsIgnoreCase("fin")) {
                    break;
                }

                System.out.print(" Cantidad unitaria: ");
                cant_unitaria = sc.nextFloat();

                System.out.print(" Precio unitario: $");
                precio_unitario = sc.nextFloat();
                sc.nextLine(); 

                precio_total = cant_unitaria * precio_unitario;
                total_venta = total_venta + precio_total;

                historial_ventas += String.format("  * %s (Cant: %.2f x $%.2f) = $%.2f\n", nombre_producto, cant_unitaria, precio_unitario, precio_total);
            }

            //Mostrar el total de la venta recién procesada
            System.out.printf(" Total de la venta (%s): $%.2f\n", codigo, total_venta);
            historial_ventas += String.format("TOTAL DE LA VENTA: $%.2f", total_venta);

            total_ventas_dia = total_ventas_dia + total_venta;
        }

        // REPORTE AL FINALIZAR EL DIA 
        System.out.println(" RESUMEN DE VENTAS DEL DÍA  ");

        if (contador_ventas > 0) {
            System.out.println(historial_ventas);
        } else {
            System.out.println("No se registraron ventas durante el día.");
        }
        // Cuántas ventas se procesaron
        System.out.println("Cantidad de ventas procesadas: " + contador_ventas);
      
        System.out.printf("Total recaudado en el día: $%.2f\n", total_ventas_dia);

        sc.close();
    }
}