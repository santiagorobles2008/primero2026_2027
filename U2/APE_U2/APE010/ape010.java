package U2.APE_U2.APE010;

import java.util.Scanner;

public class ape010 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // DECLARAMOS VARIABLES Y CONSTANTES
        final float VALOR_CAFE = 1.50f;
        final float VALOR_SANDWICH = 2.50f;
        final float VALOR_JUGO_NATURAL = 2.00f;
        int cantidad_clientes;
        String repetir = "";

        // ACUMULADORES PARA CADA PRODUCTO
        float valor_total_cafe = 0.0f;
        float valor_total_sandwich = 0.0f;
        float valor_total_jugos_naturales = 0.0f;

        // DO PRINCIPAL

        do {
            System.out.println("Ingrese la cantidad de clientes que se desea atender: ");
            cantidad_clientes = sc.nextInt();

            // FOR PARA ATENDER CADA PEDIDO DE LOS CLIENTES

            for (int cliente = 1; cliente <= cantidad_clientes; cliente++) {
                System.out.println("Ingrese el nombre del cliente " + cliente + ": ");
                String nombre_cliente = sc.next();

                int opcion;

                //do PARA COMPROBAR QUE EL USUARIO INGRESE LOS VALORES CORRECTOS
                do {
                    // IMPRIME EL MENU
                    System.out.println();
                    System.out.println("---- MENÚ DE PRODUCTOS ----");
                    System.out.println();
                    System.out.println("Ingrese el numero de acuerdo con lo que el cliente solicite ");
                    System.out.println("Escribe 1 para Café ($1.50 c/u) ");
                    System.out.println("Escribe 2 para Sandwich ($2.50 c/u)");
                    System.out.println("Escribe 3 para Jugo Natural ($2.00 c/u)");

                    opcion = sc.nextInt();

                    if (opcion < 1 || opcion > 3) {
                        System.out.println(" ¡INGRESE UN NUMERO DE PRODUCTO VALIDO!");
                        System.out.println("");
                    }
                } while (opcion < 1 || opcion > 3);

        

                switch (opcion) {
                    case 1: // Cuando desea cafe
                        System.out.println("Ingrese la cantidad de cafés que " + nombre_cliente + " desea: ");
                        int cantidad_cafe = sc.nextInt();
                        float pago_cafe = VALOR_CAFE * cantidad_cafe;
                        
                        //VALOR A COBRAR
                        valor_total_cafe = valor_total_cafe + pago_cafe;

                        //if PARA QUE AL MOMENTO DE IMPRIMIR EN PANTALLA, TENGA SENTIDO LA CANTIDAD DEL PRODUCTO 
                        if (cantidad_cafe > 1) {
                            System.out.println("El cliente " + nombre_cliente + " ha solicitado " + cantidad_cafe + " cafés, el valor total a pagar por los cafés es : $" + pago_cafe);
                        } else {
                            System.out.println("El cliente " + nombre_cliente + " ha solicitado " + cantidad_cafe  + " café, el valor a pagar por el cafe es de $" + VALOR_CAFE);
                        }
                        break;

                    case 2:// SANDWICH
                        System.out.println("Ingrese la cantidad de sandwiches que " + nombre_cliente + " desea : ");
                        int cantidad_sandwiches = sc.nextInt();
                        float pago_sandwich = VALOR_SANDWICH * cantidad_sandwiches;
                        
                        //VALOR A COBRAR
                        valor_total_sandwich = valor_total_sandwich + pago_sandwich;

                        //if PARA QUE AL MOMENTO DE IMPRIMIR EN PANTALLA, TENGA SENTIDO LA CANTIDAD DEL PRODUCTO                        
                        if (cantidad_sandwiches > 1) {
                            System.out.println("El cliente " + nombre_cliente + " ha solicitado " + cantidad_sandwiches+ " sandwiches el valor total a pagar por los sandwiches es: $" + pago_sandwich);
                        } else {
                            System.out.println("EL cliente " + nombre_cliente + " ha solicitado " + cantidad_sandwiches  + " sandwich el valor total a pagar por el sandwich es de $" + VALOR_SANDWICH);
                        }
                        break;

                    case 3: //jugos naturales
                        System.out.println("Ingrese la cantidad de jugos naturales que " + nombre_cliente + " desea: ");
                        int cantidad_jugos_naturales = sc.nextInt();
                        float pago_jugo_natural = VALOR_JUGO_NATURAL * cantidad_jugos_naturales;
                        //VALOR A COBRAR
                        valor_total_jugos_naturales = valor_total_jugos_naturales + pago_jugo_natural;

                        //if PARA QUE AL MOMENTO DE IMPRIMIR EN PANTALLA, TENGA SENTIDO LA CANTIDAD DEL PRODUCTO 
                        if (cantidad_jugos_naturales > 1) {
                            System.out.println("El cliente " + nombre_cliente + " ha solicitado "+ cantidad_jugos_naturales + " jugos naturales  el valor total a pagar por los jugos naturales es: $" + pago_jugo_natural);
                        } else {
                            System.out.println("El cliente " + nombre_cliente + " ha solicitado " + cantidad_jugos_naturales + " jugo natural el valor total a pagar por el jugo natural es $" + VALOR_JUGO_NATURAL);
                        }
                        break;
                }

            }
           
            System.out.println("¿Desea ingresar otro cliente? (Si/No)");
            repetir = sc.next();

            // SI EL USUARIO ESCRIBE "Si" VUELVE A RECORRER; CON "No" SALE Y DA LAS CUENTAS FINALES

        } while (repetir.equalsIgnoreCase("Si"));
        float total_recaudado = valor_total_cafe + valor_total_sandwich + valor_total_jugos_naturales;
        System.out.println("EL VALOR TOTAL RECAUDADO EL DIA DE HOY ES DE: $" + total_recaudado);
        System.out.println("PROGRAMA FINALIZADO, GRACIAS POR TU USO");

        sc.close();
    }

}
