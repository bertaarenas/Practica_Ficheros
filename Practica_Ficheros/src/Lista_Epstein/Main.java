package Lista_Epstein;
import java.io.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        File f = new File("lista.txt");

        System.out.println("--- BUSCADOR DE LA LISTA EPSTEIN ---");
        System.out.print("Introduce la palabra que desea buscar: ");
        String palabra= sc.nextLine();

        Buscador miBuscador = new Buscador();
        int total = miBuscador.contarPalabra(f, palabra);

        System.out.println("La palabra: " + palabra + ", aparece " + total + " veces.");
    }
}
