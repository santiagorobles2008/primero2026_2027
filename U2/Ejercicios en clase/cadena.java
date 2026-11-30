import java.util.Scanner;
public class cadena {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cadena = "nagua , 1 , 5 , 4 , ana, nombre, santiago, 6 ";

        String aux = " ";

        for (int i = 0; i < cadena.length(); i ++){


            if(cadena.charAt(i) == ','){
                System.out.println(aux.trim());
                aux = " ";
            }else {
                 aux = aux + cadena.charAt(i);
                System.out.println("ES NUMERO ---- >  "  + Character.isDigit(cadena.charAt(i)));
                System.out.println(" ES LETRA ----->  "  +Character.isLetter(cadena.charAt(i)));



            }



        }


        sc.close();

    }
}

    