import java.util.Scanner;
public class ape006 {
     public static void main (String [] args){
     //DECLARAMOS CONSTANTES y VARIABLES 
     final float GALON_LITRO = 3.78541f;
     final float PI = 3.14f;
     float galones = 0.0f;
     float  litros = 0.0f;
     float resultados_pi = 0.0f;
    
     Scanner scanner = new Scanner(System.in);

     //SOLICITAMOS AL USUARIO QUE INGRESE LOS DATOS DE ENTRADA
     System.out.print("POR FAVOR INGRESE EL VOLUMEN DE LOS GALONES: ");
     galones = scanner.nextFloat();
   
     //REALIZAMOS CALCULOS MATEMATICOS Y LOGICOS 
      litros = galones * GALON_LITRO;
      if (litros > 0){
        System.out.println(galones + " galones equivalen a " + litros + " litros");
        resultados_pi = litros * PI;
        System.out.println("Operacion realizada: Multiplicación de los litros por PI");
        System.out.print("Resultado del producto es: " + resultados_pi);
      } else {
        System.err.println("LOS RESULTADOS INGRESADOS SON INCORRECTOS");
      }
      scanner.close();

    }
   
}
