package modelo;

// Cada registro es un ejemplar (código + número de ejemplar)
public class Libro {

    public int id;
    public String codigo, titulo, autor, categoria;
    public int ejemplar;
    public String estado; // Disponible / Prestado / Dañado

    public Libro(int id, String codigo, String titulo, String autor, String categoria, int ejemplar, String estado) {
        this.id = id;
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.ejemplar = ejemplar;
        this.estado = estado;
    }
}
