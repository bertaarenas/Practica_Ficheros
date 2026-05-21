package Registro_de_usuarios;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        File f = new File("usuarios.txt");

        if (f.exists()) {
            System.out.println("-- USUARIOS REGISTRADOS --");
            Scanner lector = new Scanner(f);
            while (lector.hasNextLine()) {
                System.out.println(lector.nextLine());
            }
            lector.close();
            System.out.println("--------------------------");
        }

        System.out.println("-- CREA EL USUARIO --");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Edad: ");
        try {
            int edad = sc.nextInt();
            sc.nextLine();

            System.out.print("Correo: ");
            String email = sc.nextLine();

            Usuario nuevo = new Usuario(nombre, edad, email);

            FileWriter fw = new FileWriter(f, true);
            fw.write(nuevo.toString() + "\n");
            fw.close();

            System.out.println("Usuario guardado.");
        } catch (InputMismatchException e) {
            System.out.println("La edad tiene que ser un número entero!");
        }
    }
}