package U2.APE009;
import java.util.Locale;
import java.util.Scanner;

public class ape009 {

    public float transformarTextoNumero(String cadena) {
        String num = "";

        for (int j = 0; j < cadena.length(); j++) {
            char c = cadena.charAt(j);
            // Se incluye '-' para reconocer coordenadas negativas (NO, SO, SE)
            if (Character.isDigit(c) || c == '.' || c == '-') {
                num = num + c;
            }
        }
        return Float.parseFloat(num);
    }

    public String convertirAGeografica(float x, float y) {
        // SACAMOS EL RADIO
        double r = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
        String rumbo;

        // DEFINIMOS EL RUMBO
        if (x == 0 && y == 0) {
            rumbo = "Origen";
        } else if (x == 0 && y > 0) {
            rumbo = "N";
        } else if (x == 0 && y < 0) {
            rumbo = "S";
        } else if (x > 0 && y == 0) {
            rumbo = "E";
        } else if (x < 0 && y == 0) {
            rumbo = "O";
        } else {
            // CALCULAMOS EL ANGULO DEL RUMBO
            double angulo = Math.toDegrees(Math.atan(Math.abs(x) / Math.abs(y)));
            String ns = (y > 0) ? "N" : "S";
            String eo = (x > 0) ? "E" : "O";
            String rumboDiagonal = ns + eo; // Genera NE, NO, SE o SO

            if (Math.abs(x) == Math.abs(y)) {
                // Ángulo exacto de 45°
                rumbo = rumboDiagonal;
            } else {
                rumbo = String.format(Locale.US, "%s %.2f° %s (%s)", ns, angulo, eo, rumboDiagonal);
            }
        }

        return String.format(Locale.US, "(%.2f, %s)", r, rumbo);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ape009 rg = new ape009();
        String cadena = "";

        while (true) {
            System.out.print("Ingrese coordenadas (x, y) o 'salir': ");
            cadena = sc.nextLine().trim();

            if (cadena.equalsIgnoreCase("salir")) {
                System.out.println("Programa finalizado.");
                break;
            }

            float x = 0.0f;
            float y = 0.0f;
            String aux = "";

            for (int i = 0; i < cadena.length(); i++) {
                if (cadena.charAt(i) == ',') {
                    x = rg.transformarTextoNumero(aux);
                    aux = "";
                } else {
                    aux = aux + cadena.charAt(i);
                }
            }

            y = rg.transformarTextoNumero(aux);

            String resultado = rg.convertirAGeografica(x, y);
            System.out.println("Coordenada geográfica: " + resultado + "\n");
        }

        sc.close();
    }
}