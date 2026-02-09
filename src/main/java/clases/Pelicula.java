package clases;

public class Pelicula {

    private String titulo;
    private String genero;
    private double duracion;
    private String idioma;

    public Pelicula() {
    }

    public Pelicula(String titulo, double duracion, String genero, String idioma) {
        this.titulo = titulo;
        this.duracion = duracion;
        this.genero = genero;
        this.idioma = idioma;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String nuevoTitulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getDuracion() {
        return duracion;
    }

    public void setDuracion(double duracion) {
        this.duracion = duracion;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    @Override
    public String toString() {
        return "Pelicula{" +
                "titulo='" + titulo + '\'' +
                ", duracion='" + duracion + '\'' +
                ", genero=" + genero +
                ", idioma='" + idioma + '\'' +
                '}';
    }
}
