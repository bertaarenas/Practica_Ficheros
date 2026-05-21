package Sistema_CRUD;
public class Libro {
    String titulo;
    String autor;
    String anoPublicacion;

    public Libro(String titulo, String autor, String anoPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacion = anoPublicacion;
    }

    public String getTitulo() {return titulo;}
    public String getAutor() {return autor;}
    public String getAnoPublicacion() {return anoPublicacion;}

    @Override
    public String toString() {

        return titulo + " | " + autor + " | " + anoPublicacion;

    }

    public static Libro desdeLinea(String linea) {
        String[] partes = linea.split("|");

        if (partes.length == 3) {
            return new Libro(partes[0], partes[1], partes[2]);
        }

        return null;
    }

    public void mostrar() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor : " + autor);
        System.out.println("Año: " + anoPublicacion);
    }
}
