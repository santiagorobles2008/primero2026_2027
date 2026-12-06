import java.util.Scanner;
public class derivadas {

//FUNCION PARA LEER EL NUMERO Y EL EXPONENTE DE UN TERMINO; SEPARAR CADA UNO

public static double [] leerNumero(String termino){

    String base = "";
    String exponente = "";
    boolean leyendoExponente = false;

    /*Lee la base y el exponente de un término */

    for(int i = 0; i <= termino.length() - 1; i++){
        char c = termino.charAt(i);

        //IGNORAR ESPACIOS, PARENTESIS Y SIGNOS DE SUMA Y RESTA
        if ( c == ' ' || c == '(' ||c == ')' ){
            continue;
        }

        //SI EL CARACTER ES UNA X, ENTONCES SE EMPIEZA A LEER EL EXPONENTE
        if (c == 'x' || c == 'X'){
            leyendoExponente = true;
            continue;

        // SI LEE EL CARACTER NO LEE EL EXPONENTE, ENTONCES SE AGREGA A LA BASE
        }if ( c == '^'){
            continue;
        }
        
        if (!leyendoExponente){
            base = base + c;
        }else{ exponente = exponente + c;
        }
    }

    if(!leyendoExponente){
        exponente = "0";
    }else{
        if(base.equals("")|| base.equals("+")) {
            base = "1";
        }if (base.equals("-")){
            base = "-1";
        }if (exponente.equals("") || exponente.equals("+")){
            exponente = "1";
        }
    }
    return new double[]{Double.parseDouble(base), Double.parseDouble(exponente)};

}



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //DECLARAMOS VARIABLES
        String derivada_usuario_ingresar;
        int  categoria_derivada;
        String repetir;

        //Bucle principal

        do{
        System.out.println("Seleccione la categoría de derivada que desea calcular:");
        System.out.println("1. Constante");
        System.out.println("2. Potencia");
        System.out.println("3. Suma");
        System.out.println("4. Resta");
        System.out.println("5. Producto");
        System.out.println("6. Cociente");
        System.out.println("7. Constante por una función");
        categoria_derivada = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer del scanner

        // Validación de la categoría ingresada

        if (categoria_derivada < 1 || categoria_derivada > 7) {
            System.out.println("Categoría inválido por favor, seleccione una categoría válida.");
            repetir = "Si"; 
            continue;
        }


        switch (categoria_derivada ) {
            case 1://CONSTANTE
                System.out.println("Ingrese la constante a derivar ejemplo (5):");
                derivada_usuario_ingresar = sc.nextLine();
                System.out.println("La derivada de " + derivada_usuario_ingresar + " es 0");
                break;

            case 2: // POTENCIA
                System.out.println("Ingrese la ecuacion a derivar ejemplo (5x^3):");
                derivada_usuario_ingresar = sc.nextLine();

                double[] numero_potencia = leerNumero(derivada_usuario_ingresar);
                double base = numero_potencia[0];
                double exponente = numero_potencia[1];

                double derivada_base = base * exponente;
                double derivada_exponente = exponente - 1;

                //Condicional por si el exponente es 0, la derivada es 0
                //USUARIO INGRESA 8
                if(exponente == 0){
                    System.out.println("La derivada de " + derivada_usuario_ingresar + " es 0");
                    //USARIO INGRESA 5X
                }else if (derivada_exponente == 0){
                    System.out.println("La derivada de " + derivada_usuario_ingresar + " es " + derivada_base);
                }else{
                    System.out.println("La derivada de " + derivada_usuario_ingresar + " es " + derivada_base + "x^" + derivada_exponente);
                }
                break;

            case 3: // SUMA
                System.out.println("Ingrese la ecuacion a derivar por ejemplo ( 3.5x^2+ 3x): ");
                derivada_usuario_ingresar = sc.nextLine();
             
                String primer_termino = "";
                String segundo_termino = "";
                boolean se_encontro_mas = false;//PARA CUANDO ENCONTREMOS EL +

                for ( int i = 0; i < derivada_usuario_ingresar.length(); i++){
                    char caracter = derivada_usuario_ingresar.charAt(i);

                    
                    if( i > 0 && caracter == '+'&& derivada_usuario_ingresar.charAt(i-1) != '^'){
                        se_encontro_mas = true;
                        continue;
                    }
                    if (!se_encontro_mas){
                        primer_termino = primer_termino + caracter;
                    }else{
                        segundo_termino = segundo_termino + caracter;
                    }
                }
                double[] termino = leerNumero(primer_termino);
                String derivada_primer_termino = (termino[1] == 0) ? "0" : (termino[0] * termino[1]) + "x^" + (termino[1] - 1);

                // 2. Reutilizas la misma variable 'termino' para el segundo término (sin poner double[] otra vez)
                termino = leerNumero(segundo_termino);
                String derivada_segundo_termino = (termino[1] == 0) ? "0" : (termino[0] * termino[1]) + "x^" + (termino[1] - 1);

                System.out.println("La derivada de " + derivada_usuario_ingresar + " es " + derivada_primer_termino + " + " + derivada_segundo_termino);
                break;

            case 4://RESTA
                System.out.println("Ingrese la ecuacion a derivar por ejemplo ( 3.5x^2- 3x): ");
                derivada_usuario_ingresar = sc.nextLine();

                String primer_termino_resta = "";
                String segundo_termino_resta = "";
                boolean se_encontro_menos = false;

                for ( int i = 0; i < derivada_usuario_ingresar.length(); i++){
                    char caracter = derivada_usuario_ingresar.charAt(i);
                    if( i > 0 && caracter == '-' && derivada_usuario_ingresar.charAt(i-1) != '^'){
                        se_encontro_menos = true;
                        continue;
                    }
                    if (!se_encontro_menos){
                        primer_termino_resta = primer_termino_resta + caracter;
                    }else{
                        segundo_termino_resta = segundo_termino_resta + caracter;
                    }
                }
                double[] termino_resta = leerNumero(primer_termino_resta);
                String derivada_primer_termino_resta = (termino_resta[1] == 0) ? "0" : (termino_resta[0] * termino_resta[1]) + "x^" + (termino_resta[1] - 1); 

                double[] termino_segundo_resta = leerNumero(segundo_termino_resta);
                String derivada_segundo_termino_resta = (termino_segundo_resta[1] == 0) ? "0" : (termino_segundo_resta[0] * termino_segundo_resta[1]) + "x^" + (termino_segundo_resta[1] - 1);

                System.out.println("La derivada de " + derivada_usuario_ingresar + " es " + derivada_primer_termino_resta + " - " + derivada_segundo_termino_resta);
                break;
                
            case 5://PRODUCTO
                System.out.println("Ingrese la ecuacion a derivar por ejemplo ( 3.5x^2* 3x): ");
                derivada_usuario_ingresar = sc.nextLine();

                String primer_termino_producto = "";
                String segundo_termino_producto = "";
                boolean se_encontro_producto = false;

                for (int i = 0; i < derivada_usuario_ingresar.length(); i++){
                    char caracter = derivada_usuario_ingresar.charAt(i);

                    if(caracter == '*'){
                        se_encontro_producto = true;
                        continue;
                    }
                    if(!se_encontro_producto){
                        primer_termino_producto = primer_termino_producto + caracter;
                    }else{
                        segundo_termino_producto = segundo_termino_producto + caracter;
                    }
                }

                double[] primer_termino_derivado_producto = leerNumero(primer_termino_producto);
                double[] segundo_termino_derivado_producto = leerNumero(segundo_termino_producto);

                String derivada_primer_termino_producto = (primer_termino_derivado_producto [1] == 0)? "0" : (primer_termino_derivado_producto[0] * primer_termino_derivado_producto [1]) + "x^" + (primer_termino_derivado_producto[1] - 1);
                String derivada_segundo_termino_producto = (segundo_termino_derivado_producto [1] == 0)? "0" : (segundo_termino_derivado_producto[0] * segundo_termino_derivado_producto [1]) + "x^" + (segundo_termino_derivado_producto[1] - 1);

                System.out.println("La derivada de " + derivada_usuario_ingresar + " es (" + derivada_primer_termino_producto + " * " + segundo_termino_producto.trim() + ") + (" + primer_termino_producto.trim() + " * " + derivada_segundo_termino_producto + ")");                    break;

            case 6://COCIENTE
                System.out.println("Ingrese la ecuacion a derivar por ejemplo ( 3.5x^2/ 3x): ");
                derivada_usuario_ingresar = sc.nextLine();

                String numerador = "";
                String denominador = "";
                boolean se_encontro_cociente = false;

                for (int i = 0; i < derivada_usuario_ingresar.length(); i++){
                    char caracter = derivada_usuario_ingresar.charAt(i);

                    if(caracter == '/'){
                        se_encontro_cociente = true;
                        continue;
                    }
                    if(!se_encontro_cociente){
                        numerador = numerador + caracter;
                    }else{
                        denominador = denominador + caracter;
                    }
                }

                double[] numerador_derivado = leerNumero(numerador);
                double[] denominador_derivado = leerNumero(denominador);    
                
                String derivada_numerador = (numerador_derivado [1] == 0)? "0" : (numerador_derivado[0] * numerador_derivado [1]) + "x^" + (numerador_derivado[1] - 1);
                String derivada_denominador = (denominador_derivado [1] ==  0)? "0" : (denominador_derivado[0] * denominador_derivado [1]) + "x^" + (denominador_derivado[1] - 1);  

                System.out.println("La derivada de " + derivada_usuario_ingresar + " es (" + derivada_numerador + " * " + denominador + " - " + numerador + " * " + derivada_denominador + ") / (" + denominador + ")^2");

                break;

            case 7://CONSTANTE POR UNA FUNCION
                System.out.println("Ingrese la ecuacion a derivar por ejemplo ( 3.5x^2): ");
                derivada_usuario_ingresar = sc.nextLine();  

                double[] numero_constante_funcion = leerNumero(derivada_usuario_ingresar);
                double base_constante_funcion = numero_constante_funcion[0];
                double exponente_constante_funcion = numero_constante_funcion[1];   

                double derivada_base_constante_funcion = base_constante_funcion * exponente_constante_funcion;  
                double derivada_exponente_constante_funcion = exponente_constante_funcion - 1;  

                if(exponente_constante_funcion == 0){
                    System.out.println("La derivada de " + derivada_usuario_ingresar + " es 0");
                }else if (derivada_exponente_constante_funcion == 0){
                    System.out.println("La derivada de " + derivada_usuario_ingresar + " es " + derivada_base_constante_funcion);
                }else{ 
                    System.out.println("La derivada de " + derivada_usuario_ingresar + " es " + derivada_base_constante_funcion + "x^" + derivada_exponente_constante_funcion);
                }



                break;

        
            }
       
            System.out.println("¿Desea calcular otra derivada? (Si/No)");
            repetir = sc.nextLine();

        }while(repetir.equalsIgnoreCase("Si") || repetir.equalsIgnoreCase("si"));

    
        sc.close();
    }
}