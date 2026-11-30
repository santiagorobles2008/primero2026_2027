import java.util.Scanner;
public class practicaIfelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in );

        float calificacion = 0.0f;
        String  estado = " ";

        System.err.println("------INGRESE SU CALIFICACION--------");
        calificacion = sc.nextFloat();

        if(calificacion >= 9 && calificacion <= 10 ){
            estado = "Sobresaliente";
        }else if (calificacion >= 7.0 && calificacion <= 8.9){
            estado = "Notable";
        }else if (calificacion >= 5.0 && calificacion <= 6.9){
            estado = "Aprobado";
        }else if(calificacion >= 0.0 && calificacion <= 4.9){
            estado = "Reprobado";
        }else{
            System.out.println("Los datos ingresados son incorrectos");
        }
        System.err.println("El equivalente cualitativo de la nota "+ calificacion + " es " + estado);
        sc.close();



    }
    
}
