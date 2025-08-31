import biblioteca.Autor;
import biblioteca.Libro;
import biblioteca.LibroxUsuarios;
import biblioteca.Usuario;

import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import java.util.ArrayList;

public class Menu {
    static void lanzarmenu() {
        System.out.println("-----Ingrese la opcion-----");
        System.out.println("1. Ingresar autor");
        System.out.println("2. Ingresar libro");
        System.out.println("3. Ingresar usuario");
        System.out.println("4. Ingresar prestamo");
        System.out.println("5. Listar usuarios");
        System.out.println("6. Listar libro disponible");
        System.out.println("7. Listar Autores");
        System.out.println("8. Mostrar todos los libros de un autor");
        System.out.println("9. Salir");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Autor> autores = new ArrayList();
        ArrayList<Libro> libros = new ArrayList();
        ArrayList<Usuario> usuarios = new ArrayList();
        ArrayList<LibroxUsuarios> prestamos = new ArrayList();
        int opcion = 0;
        System.out.println("****Biblioteca corre y no mueras****");
        lanzarmenu();
        opcion = Integer.parseInt(sc.nextLine());
        boolean salir = false;
        while (!salir) {
            switch (opcion) {
                case 1:
                    System.out.println("Ingrese el nombre de la autor: ");
                    String nombre = sc.nextLine();
                    System.out.println("Ingrese el pais del autor: ");
                    String pais = sc.nextLine();
                    Autor autor = new Autor(nombre, pais);
                    autores.add(autor);
                    break;
                case 2:
                    System.out.println("Ingrese el codigo del autor: ");
                    Long codigo = Long.parseLong(sc.nextLine());
                    Autor w=null;
                    for(int i = 0; i < autores.size(); i++) {
                        if(autores.get(i).getId()==codigo){
                            w = autores.get(i);
                            break;
                        }
                    }
                    if(w==null){
                        System.out.println("El codigo del autor no existe");
                        System.out.println("Que pendejo");
                    } else {
                        System.out.println("Ingrese el codigo dle libro: ");
                        long idlibro = Long.parseLong(sc.nextLine());
                        System.out.println("Ingrese el nombre del libro: ");
                        String nombrelibro = sc.nextLine();
                        System.out.println("Ingrese el genero del libro: ");
                        String genero = sc.nextLine();
                        System.out.println("Ingrese el año de publicacion: ");
                        int annoPublicacion = Integer.parseInt(sc.nextLine());
                        boolean disponible = true;
                        Libro z = new Libro(idlibro, nombrelibro, genero,annoPublicacion, disponible, w);
                        libros.add(z);
                    }
                    break;

                case 3:
                    System.out.println("Ingrese el id del usuario: ");
                    long idUusario = Long.parseLong(sc.nextLine());
                    System.out.println("Ingrese el nombre del usuario: ");
                    String nombreUusario = sc.nextLine();
                    System.out.println("Ingrese el correo del usuario: ");
                    String correo = sc.nextLine();
                    System.out.println("Ingrese el telefono del usuario: ");
                    String telefono = sc.nextLine();
                    Usuario us= new Usuario(idUusario, nombreUusario, correo, telefono);
                    usuarios.add(us);
                    break;

                case 4:
                    //verificar que esxita el id dle libro y id de usuario
                    System.out.println("Ingrese el id del libro: ");
                    long idLibro = Long.parseLong(sc.nextLine());
                    System.out.println("Ingrese la cedula del usuario: ");
                    long idUs = Long.parseLong(sc.nextLine());
                    Libro l=null;
                    Usuario u=null;
                    for(int i = 0; i < libros.size(); i++) {
                        if(libros.get(i).getId()==idLibro){
                           l=libros.get(i);
                           break;
                        }
                    }
                    for(int i = 0; i < usuarios.size(); i++) {
                        if(usuarios.get(i).getId()==idUs){
                            u=usuarios.get(i);
                            break;
                        }
                    }
                    if(l==null || u==null){
                        System.out.println("El usuario o libro no existe");
                        break;
                    }
                    System.out.println("Ingrese el codigo del prestamo ");
                    long idPrestamo = Long.parseLong(sc.nextLine());
                    String fecha = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss").format(LocalDateTime.now());
                    LibroxUsuarios prestamo = new LibroxUsuarios(idPrestamo,fecha,l,u);
                    prestamos.add(prestamo);
                    break;



                case 5:
                    for(int i = 0; i < usuarios.size(); i++) {
                            System.out.println(usuarios.get(i).getNombre());
                    }
                    break;

                case 6:

                    for(int i = 0; i < libros.size(); i++) {
                        if(libros.get(i).isDisponible()){
                        System.out.println(libros.get(i).getTitulo());
                        System.out.println(libros.get(i).getAutor().getNombre());
                        }
                    }
                    break;

                case 7:
                    for(int i = 0; i < autores.size(); i++) {
                        System.out.println("Autor: "+ autores.get(i).getNombre() + "codigo" +autores.get(i).getId());
                    }

                    break;

                case 8:
                    System.out.println("Ingrese el autor a buscar: ");
                    String serchautor = sc.nextLine();
                    for(int i = 0; i < autores.size(); i++) {
                        if (serchautor.equals(autores.get(i).getNombre())) {
                            for (int j = 0; j < libros.size(); j++) {
                                if (libros.get(j).getAutor().getId() == autores.get(i).getId()) {
                                    System.out.println("   Libro: " + libros.get(j).getTitulo());
                                }
                            }
                        }
                    }


                    break;

                case 9:
                    salir = true;
                    System.out.println("Suerte mi perrito" + " mi veci");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }
            lanzarmenu();
            opcion = Integer.parseInt(sc.nextLine());
        }

    }


}



