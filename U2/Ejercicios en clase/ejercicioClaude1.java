/* Ejercicio 1: Contar vocales (for + if + contador)

Dada la frase "programacion en java", cuenta cuántas vocales tiene.

Recorre la frase con for.
Usa un contador que suba de 1 en 1 cuando el carácter sea vocal.

Salida esperada: Vocales: 8 */




public class ejercicioClaude1 {
    public static void main(String[] args) {

        String frase = "programacion en java ";
        char vocal = ' ';
        int contador = 0;
        

        for (int i = 0; i < frase.length(); i++){
            vocal = frase.charAt(i);
            if( vocal == 'a' || vocal == 'e' || vocal == 'i'|| vocal == 'o' || vocal == 'u'){

                contador++;

       

            }

        }
        System.out.println(" CANTIDAD DE LETRAS : " + contador);

     

    }


    
}
