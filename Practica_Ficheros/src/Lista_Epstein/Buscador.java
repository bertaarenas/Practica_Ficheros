package Lista_Epstein;
import java.io.*;
import java.util.Scanner;
public class Buscador {

    public int contarPalabra(File f, String palabraBusqueda) throws IOException {
        int contador = 0;
        Scanner lector = new Scanner(f);

        while (lector.hasNext()) {
            String palabraActual = lector.next();
            if (palabraActual.equals(palabraBusqueda)) {
                contador++;
            }
        }

        lector.close();
        return contador;
    }
}
