package clases;

import java.util.ArrayList;
import java.util.List;

public class Plataforma {
    private List<Pelicula> contenido;

    public Plataforma() {
        this.contenido = new ArrayList<>();
    }

    public void agregarPelicula(Pelicula elemento){
        this.contenido.add(elemento);
    }

    public List<Pelicula> listarContenido() {
        contenido.forEach(contenido -> System.out.println("TITULO: " + contenido.getTitulo() +
                " DURACION: " + contenido.getDuracion() +
                " GENERO: " + contenido.getGenero() +
                " IDIOMA: " + contenido.getIdioma()));
        return List.of();
    }

    public  List<Pelicula> listarTitulos(){
         contenido.forEach( contenido -> System.out.println(contenido.getTitulo()));
         return List.of();
    }

    public void actualizarPelicula(String titulo, String nuevoTitulo, double duracion, String genero, String idioma){
       for (Pelicula pelicula:contenido){
            if (pelicula.getTitulo().equalsIgnoreCase(titulo.trim())){
                pelicula.setTitulo(nuevoTitulo);
                pelicula.setDuracion(duracion);
                pelicula.setGenero(genero);
                pelicula.setIdioma(idioma);
                System.out.println("Resultado: " + pelicula);
                return;
            }
       }
    }
    public boolean eliminarPelicula(String titulo) {
        for (Pelicula pelicula : contenido) {
            if (pelicula.getTitulo().equals(titulo)) {
                return contenido.remove(pelicula);
            }
        }
        return false;
    }
    public int cantidadPeliculas(){
        return contenido.size();
    }
}
