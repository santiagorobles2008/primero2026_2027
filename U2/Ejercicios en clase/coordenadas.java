import java.util.Scanner;

public class coordenadas {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);


        // DECLARAMOS VARIABLES
        double coordenadas_x;
        double coordenadas_y;
        int grados;

        // SOLICITAMOS AL USUARIO QUE INGRESE LAS COORDENADAS
        System.out.println("INGRESE LA COORDENADA EN X: ");
        coordenadas_x = sc.nextDouble();
        System.out.println("INGRESE LA COORDENADA EN Y: ");
        coordenadas_y = sc.nextDouble();

        // CONVERTIMOS

        double geograficas = Math.toDegrees(Math.atan2(Math.abs(coordenadas_x), Math.abs(coordenadas_y)));

        // ANGULO A GRADOS ENTEROS
        grados = (int) Math.round(geograficas);

        // ARMAMOS EL RUMBO SEGUN EL CUADRANTE
        String rumbo;
        if (coordenadas_x >= 0 && coordenadas_y >= 0) {
            rumbo = "N" + grados + "E";
        } else if (coordenadas_x < 0 && coordenadas_y >= 0) {
            rumbo = "N" + grados + "O";
        } else if (coordenadas_x >= 0 && coordenadas_y < 0) {
            rumbo = "S" + grados + "E";
        } else {
            rumbo = "S" + grados + "O";
        }

        // MOSTRAMOS EL RESULTADO (tamaño_vector ; rumbo)
        System.out.println("("+ rumbo + ")");

        sc.close(); 
     }

}




