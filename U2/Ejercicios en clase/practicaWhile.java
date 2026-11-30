import java.util.Scanner;
public class practicaWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int CONSTANTE_SECRETA = 42;
        int intento = 0;
        int contador = 0;

        System.out.println("ADIVINA EL NUMERO SECRETO");
        
            

        while (intento != CONSTANTE_SECRETA) {
            System.out.println("Ingresa tu numero: ");
            intento = sc.nextInt();
            contador ++;

             if ( intento < 0 || intento > 100){
                System.out.println("INGRESE UN NUMERO CORRECTO ");
            continue;}

           

            if (intento < CONSTANTE_SECRETA){
                System.out.println("Mas alto");
            }else if (intento > CONSTANTE_SECRETA){
                System.out.println("Mas bajo");
            }else{
                System.out.println("El numero es el correcto");
            }
            
            }
        
        System.out.println("El numero correcto era "+ CONSTANTE_SECRETA + "y te tomo " + contador + " intentos ");





        sc.close();

    }
    
}
