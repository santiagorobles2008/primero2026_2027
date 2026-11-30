import java.util.Scanner; 
public class practicaSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //DECLARAMOS VARIABLES DE ENTRADA

        float a = 0.0f;
        float b = 0.0f;
        float c = 0.0f;
        int opcion = 0;

        System.out.println("------BIENVENIDO A LA CALCULADORA------");
        System.out.println("Oprime 1 para Suma");
        System.out.println("Oprime 2 para Resta");
        System.out.println("Oprime 3 para Multiplicacion");
        System.out.println("Oprime 4 para Division");
        
        opcion = sc.nextInt();

        System.out.println("Ingrese el primer numero: ");
        a = sc.nextFloat();

        System.out.println("Ingrese el segundo numero : ");
        b = sc.nextFloat();

        switch (opcion) {
            case 1:
                c = a + b;
                System.out.println("La suma de " + a + " mas " + b + " es: " + c );
                break;

            case 2:
                c = a - b;
                System.out.println("La resta de " + a + " menos " + b + " es: " + c );
                break; 

            case 3:
                c = a * b;
                System.out.println("La multiplicacion  de " + a + " por  " + b + " es: " + c );
                break;
            
            case 4:
                 if ( b <= 0){
                    System.out.println("Opcion inavalida vuelvalo a intentar ");
                }else{
                c = a / b;
                System.out.println("La division   de " + a + " entre   " + b + " es: " + c );
               }
               break;
                default: 
                System.out.println("Opcion no valida");
                break;
                
                
        }
    
    

        sc.close();
    }
    
}
