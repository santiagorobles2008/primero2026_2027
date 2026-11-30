import java.util.Scanner;
public class palabrainversa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String palabra_usuario = " ";
        String res = "";
        System.out.println("Ingrese la palabra: ");
        palabra_usuario = sc.next();

        for(int i = 0; i < palabra_usuario.length(); i++){
            res = res + palabra_usuario.charAt(i);
        }


        System.out.println("La palabra invertida es: " + res);
        sc.close();
        



    }   
    

    
}
