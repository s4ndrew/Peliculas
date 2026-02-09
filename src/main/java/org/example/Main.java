package org.example;

import clases.Pelicula;
import clases.Plataforma;
import clases.Utils;
public class Main {
    private static final int AGREGAR = 1;
    private static final int EDITAR = 2;
    private static final int ELIMINAR = 3;
    private static final int LISTAR = 4;
    private static final int LISTAR_TITULOS = 5;
    private static final int SALIR = 6;

    public static void main(String[] args) {
        Plataforma plataforma = new Plataforma();
        dataContenido(plataforma);
    while (true){
        System.out.println("Cantidad de peliculas de entretenimiento: " + plataforma.cantidadPeliculas());
        int opcionElegida = Utils.escanearNumeroEntero("""
                Elegi una opcion
                1. Agregar
                2. Editar
                3. Eliminar
                4. Listar
                5. Mostrar titulos
                6. Salir
                """);

        System.out.println( "La opcion elegida es " + opcionElegida );
        switch (opcionElegida){
            case AGREGAR -> {
                System.out.println("Agregar nuevo contenido");

                String titulo = Utils.escanearTexto("Ingresar titulo");
                double duracion = Utils.escanearNumeroDouble("Ingresar duracion");
                String genero = Utils.escanearTexto("Ingresar genero");
                String idioma = Utils.escanearTexto("Ingresar idioma");

                Pelicula pelicula = new Pelicula(titulo,duracion,genero,idioma);
                plataforma.agregarPelicula(pelicula);

            }
            case EDITAR -> {
                System.out.println("Estas dentro de la opcion editar");

                String tituloBuscar = Utils.escanearTexto("Ingrese Pelicula a actualizar");
                String nuevoTitulo = Utils.escanearTexto("Nuevo titulo");
                /*
                double duracion = Utils.escanearNumeroDouble("Duracion");
                String genero = Utils.escanearTexto("Genero");
                String idioma = Utils.escanearTexto("Idioma"); */
                //plataforma.listarContenido();
                plataforma.actualizarPelicula(tituloBuscar,nuevoTitulo,3.2,"Animada","Aleman");
            }
            case ELIMINAR -> {
                 String tituloEliminar = Utils.escanearTexto("Ingrese titulo a eliminar");
                 plataforma.eliminarPelicula(tituloEliminar);
                 System.out.println("Se elimino: " + tituloEliminar);
            }
            case LISTAR -> {
                System.out.println("LISTA DE PELICULAS");
                plataforma.listarContenido();
            }
            case LISTAR_TITULOS -> {
                System.out.println("TITULOS");
                plataforma.listarTitulos();
            }
            case SALIR -> {
                System.exit(0);
            }
        }
    }



    }
    public static void dataContenido(Plataforma elemento){
        elemento.agregarPelicula(new Pelicula("RayoMacQeen",34.6,"Animada","Español"));
        elemento.agregarPelicula(new Pelicula("Harry Potter",69.6,"Fantasia","Español"));
        elemento.agregarPelicula(new Pelicula("Medalla de Honor",89.9,"Accion","Español"));
        elemento.agregarPelicula(new Pelicula("Rey Leon",78.6,"Animada","Español"));
    }
}