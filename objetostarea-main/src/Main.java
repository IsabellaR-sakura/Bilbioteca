import biblioteca.Autor;
import biblioteca.Libro;
import biblioteca.LibroxUsuarios;
import biblioteca.Usuario;

import java.awt.print.Book;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Autor> autores = new ArrayList();
        Autor autor = new Autor("Valentina",
                "Chichombia");
        Libro libro = new Libro(1,"No es un mes contigo",
                "No es nada romántico",2025,
                false,autor);
        Libro libro2 = new Libro(2,"No perder POO",
                "Tortura psicológica",2025,
                true,autor);

        Autor samuel=new Autor("Cristina la Malvada"
                ,"España");
        Autor sebas=new Autor("Cristal",
                "Belice");
        Libro librito=new Libro(3,"Mi vida en las calles de Barcelona",
                "Biografía",2028,true,samuel);
        Libro memorias=new Libro(4,"Memorias de una ....",
                "Aventura",2024,true,sebas);
        autores.add(samuel);
        autores.add(sebas);
        autores.add(autor);

        for(int i = 0; i < autores.size(); i++) {
            System.out.println("Autor: "+ autores.get(i).getNombre() + autores.get(i).getPais());
        }



        ArrayList<Libro> libros = new ArrayList();
        libros.add(librito);
        libros.add(memorias);
        libros.add(libro);
        libros.add(libro2);



        System.out.println(libro2.isDisponible());
        Usuario jp=new Usuario(1,"Juan Pablo",
                "xxx@xxx.com","32554");
        LibroxUsuarios w=new LibroxUsuarios(
                1,"25/08/25",libro2,jp
        );
        System.out.println(libro2.isDisponible());
        //Crear un menú para Juan Pablo
        //Muestre los libros disponibles
        //Muestre los autores y sus libros
        //Pueden prestar libros
        //Mostrar el historial de los prestamos de los libros
        //Mostrar los prestamos realizados por JP

    }
}
