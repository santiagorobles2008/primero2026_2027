import java.util.Scanner;

public class numPerfecto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String repetir = "Si";
      

        do{
            System.out.print("Ingrese un número: ");
            int numero = sc.nextInt();
            int sumaDivisores = 0;


             for (int i = 1; i < numero; i++) {
                if (numero % i == 0) {
                sumaDivisores = sumaDivisores + i;
                }
             }

            if (sumaDivisores == numero) {
               System.out.println(numero + " es un número perfecto.");
               } else {
               System.out.println(numero + " no es un número perfecto.");
               }

            System.out.print("¿Desea ingresar otro número? (Si/No): ");
            repetir = sc.next();
        
        }
        while(repetir.equalsIgnoreCase("Si"));
        System.out.println("Programa finalizado.");

        

        sc.close();

    }
    

}

