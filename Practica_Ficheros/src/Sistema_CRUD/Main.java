package Sistema_CRUD;
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    private static final String ARCHIVO = "libros.txt";

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        int opcion = 0;

        while (opcion != 5) {
            System.out.println("-- MENÚ --");
            System.out.println("1. Añadir libro");
            System.out.println("2. Mostrar libros");
            System.out.println("3. Modificar libro");
            System.out.println("4. Eliminar libro");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    anadirLibro(sc);
                    break;
                case 2:
                    mostrarLibros();
                    break;
                case 3:
                    modificarLibro(sc);
                    break;
                case 4:
                    eliminarLibro(sc);
                    break;
                case 5:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }

        sc.close();
    }

    private static ArrayList<String[]> leerLibros() throws IOException {
        ArrayList<String[]> lista = new ArrayList<>();
        File archivo = new File(ARCHIVO);

        if (!archivo.exists()) {
            return lista;
        }

        BufferedReader br = new BufferedReader(new FileReader(archivo));
        String linea;
        while ((linea = br.readLine()) != null) {
            String[] campos = linea.split(";");
            if (campos.length == 3) {
                lista.add(campos);
            }
        }
        br.close();
        return lista;
    }

    private static void guardarLibros(ArrayList<String[]> lista) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO));
        for (String[] libro : lista) {
            bw.write(libro[0] + ";" + libro[1] + ";" + libro[2]);
            bw.newLine();
        }
        bw.close();
    }


    private static void anadirLibro(Scanner teclado) throws IOException {
        System.out.print("Título: ");
        String titulo = teclado.nextLine();
        System.out.print("Autor: ");
        String autor = teclado.nextLine();
        System.out.print("Año: ");
        String ano = teclado.nextLine();

        ArrayList<String[]> lista = leerLibros();
        lista.add(new String[]{titulo, autor, ano});
        guardarLibros(lista);
        System.out.println("Libro añadido.");
    }

    private static void mostrarLibros() throws IOException {
        ArrayList<String[]> lista = leerLibros();

        if (lista.isEmpty()) {
            System.out.println("No hay libros.");
            return;
        }

        for (int i = 0; i < lista.size(); i++) {
            String[] libro = lista.get(i);
            System.out.println((i + 1) + ". " + libro[0] + " - " + libro[1] + " (" + libro[2] + ")");
        }
    }

    private static void modificarLibro(Scanner teclado) throws IOException {
        ArrayList<String[]> lista = leerLibros();

        if (lista.isEmpty()) {
            System.out.println("No hay libros para modificar.");
            return;
        }

        mostrarLibros();
        System.out.print("Número del libro a modificar: ");
        int numero = teclado.nextInt();
        teclado.nextLine();

        if (numero < 1 || numero > lista.size()) {
            System.out.println("Número no válido.");
            return;
        }

        String[] libro = lista.get(numero - 1);

        System.out.print("Nuevo título: ");
        String nuevoTitulo = teclado.nextLine();
        System.out.print("Nuevo autor: ");
        String nuevoAutor = teclado.nextLine();
        System.out.print("Nuevo año: ");
        String nuevoAno = teclado.nextLine();

        if (!nuevoTitulo.isEmpty()) {
            libro[0] = nuevoTitulo;
        }
        if (!nuevoAutor.isEmpty()) {
            libro[1] = nuevoAutor;
        }
        if (!nuevoAno.isEmpty()) {
            libro[2] = nuevoAno;
        }

        guardarLibros(lista);
        System.out.println("Libro modificado.");
    }

    private static void eliminarLibro(Scanner teclado) throws IOException {
        ArrayList<String[]> lista = leerLibros();

        if (lista.isEmpty()) {
            System.out.println("No hay libros para eliminar.");
            return;
        }

        mostrarLibros();
        System.out.print("Número del libro a eliminar: ");
        int numero = teclado.nextInt();
        teclado.nextLine();

        if (numero < 1 || numero > lista.size()) {
            System.out.println("Número no válido.");
            return;
        }

        lista.remove(numero - 1);
        guardarLibros(lista);
        System.out.println("Libro eliminado.");
    }
}