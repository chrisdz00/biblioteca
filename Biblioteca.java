import java.util.*;

public class Biblioteca {
    static class Libro {
        String titulo, autor, codigo;
        boolean disponible = true;

        Libro(String titulo, String autor, String codigo) {
            this.titulo = titulo;
            this.autor = autor;
            this.codigo = codigo;
        }

        void mostrar() {
            System.out.println("El libro se llama: " + titulo);
            System.out.println("El autor es: " + autor);
            System.out.println("Su coidigo es: " + codigo);
            if (disponible) {
                System.out.println(" se puede prestar");
            } else {
                System.out.println("Ya lo tienen prestado");
            }
            System.out.println();

        }
    }

    static class Usuario {
        String nombre, id;
        ArrayList<String> librosPrestados = new ArrayList<>();

        Usuario(String nombre, String id) {
            this.nombre = nombre;
            this.id = id;
        }

        boolean puedePrestar() {
            return librosPrestados.size() < 3;
        }

        void mostrar() {
            System.out.println("Nombre del usuario: " + nombre);
            System.out.println("Identificacion: " + id);
            System.out.println("Libros que tiene: " + librosPrestados.size());
            if (!librosPrestados.isEmpty()) {
                System.out.println("Codigos de libros: " + librosPrestados);
            }
            System.out.println();
        }
    }

    static ArrayList<Libro> libros = new ArrayList<>();
    static ArrayList<Usuario> usuarios = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("BIENVENIDO");
            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Prestar libro");
            System.out.println("4. Devolver libro");
            System.out.println("5. Ver libros");
            System.out.println("6. Ver usuarios");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1 -> registrarLibro();
                case 2 -> registrarUsuario();
                case 3 -> prestarLibro();
                case 4 -> devolverLibro();
                case 5 -> mostrarLibros();
                case 6 -> mostrarUsuarios();
                case 0 -> {
                    System.out.println("adios");
                    return;
                }
                default -> System.out.println("Opción no valida.");
            }
        }
    }

    static void registrarLibro() {
        System.out.print("Título: ");
        String t = sc.nextLine();
        System.out.print("Autor: ");
        String a = sc.nextLine();
        System.out.print("Código: ");
        String c = sc.nextLine();
        libros.add(new Libro(t, a, c));
    }

    static void registrarUsuario() {
        System.out.print("Nombre: ");
        String n = sc.nextLine();
        System.out.print("ID: ");
        String id = sc.nextLine();
        usuarios.add(new Usuario(n, id));
    }

    static void prestarLibro() {
        System.out.print("Codigo del libro: ");
        String cod = sc.nextLine();
        System.out.print("ID del usuario: ");
        String id = sc.nextLine();
        Libro libro = buscarLibro(cod);
        Usuario user = buscarUsuario(id);
        if (libro == null || user == null) {
            System.out.println("Libro o usuario no encontrado.");
        } else if (!libro.disponible) {
            System.out.println("Libro no disponible.");
        } else if (!user.puedePrestar()) {
            System.out.println("Usuario ya tiene 3 libros.");
        } else {
            libro.disponible = false;
            user.librosPrestados.add(cod);
            System.out.println("Prestamo exitoso.");
        }
    }

    static void devolverLibro() {
        System.out.print("Codigo del libro: ");
        String cod = sc.nextLine();
        Libro libro = buscarLibro(cod);
        if (libro == null || libro.disponible) {
            System.out.println("Libro no encontrado o no esta prestado.");
            return;
        }
        for (Usuario u : usuarios) {
            if (u.librosPrestados.contains(cod)) {
                u.librosPrestados.remove(cod);
                libro.disponible = true;
                System.out.println("Hubo retraso? (s/n): ");
                String r = sc.nextLine();
                if (r.equalsIgnoreCase("s")) {
                    System.out.println("Multa: $500 por día de retraso.");
                } else {
                    System.out.println("Devolución exitosa.");
                }
                return;
            }
        }
    }

    static void mostrarLibros() {
        for (Libro l : libros)
            l.mostrar();
    }

    static void mostrarUsuarios() {
        for (Usuario u : usuarios)
            u.mostrar();
    }

    static Libro buscarLibro(String cod) {
        for (Libro l : libros)
            if (l.codigo.equals(cod))
                return l;
        return null;
    }

    static Usuario buscarUsuario(String id) {
        for (Usuario u : usuarios)
            if (u.id.equals(id))
                return u;
        return null;
    }
}