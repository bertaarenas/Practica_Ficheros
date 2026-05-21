package Registro_de_usuarios;
public class Usuario {

    String nombre;
    int edad;
    String email;

    public Usuario(String nombre, int edad, String email) {
        this.nombre = nombre;
        this.edad = edad;
        this.email = email;
    }

    public String getNombre() {return nombre;}
    public int getEdad() {return edad;}
    public String getEmail() {return email;}

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | Edad: " + edad + " años | Correo: " + email;
    }
}
