import java.util.ArrayList;
import java.util.Scanner;

// clase principal que gestiona toda la mediateca
public class GestorMediateca {
    // lista donde se guardan todos los items de la biblioteca
    private static ArrayList<ItemBiblioteca> catalogo = new ArrayList<>();
    // scanner para leer del teclado en toda la aplicación
    private static Scanner sc = new Scanner(System.in);
    
    // punto de entrada del programa
    public static void main(String[] args) {
        // crea 3 items de prueba al iniciar
        catalogo.add(new Libro("l001", "cien años de soledad", "gabo"));
        catalogo.add(new Revista("r001", "el país", 1256));
        catalogo.add(new DVD("d001", "el padrino", "coppola"));
        
        int opcion;
        // bucle principal que mantiene el menú activo
        do {
            mostrarMenu();  // muestra las opciones disponibles
            opcion = Integer.parseInt(sc.nextLine());  // lee la opción del usuario
            
            // switch ejecuta función según opción elegida
            switch(opcion) {
                case 1: mostrarCatalogo(); break;      // muestra lista completa
                case 2: anadirItem(); break;           // añade nuevo item
                case 3: modificarTitulo(); break;      // cambia título existente
                case 4: prestarItem(); break;          // presta item disponible
                case 5: devolverItem(); break;         // devuelve item prestado
                case 6: 
                    System.out.println("saliendo...");
                    break;  // termina programa
                default: 
                    System.out.println("opción no válida");
            }
        } while(opcion != 6);  // repite hasta elegir salir
    }
    
    // muestra menú con todas las opciones
    private static void mostrarMenu() {
        System.out.println("\n--- gestor mediateca ---");
        System.out.println("1. mostrar catálogo");
        System.out.println("2. añadir nuevo item");
        System.out.println("3. modificar título");
        System.out.println("4. prestar item");
        System.out.println("5. devolver item");
        System.out.println("6. salir");
        System.out.print("elige opción: ");
    }
    
    // muestra todos los items del catálogo con su estado
    private static void mostrarCatalogo() {
        System.out.println("\ncatálogo:");
        if (catalogo.isEmpty()) {
            System.out.println("no hay items");
            return;
        }
        // recorre toda la lista mostrando cada item
        for (ItemBiblioteca item : catalogo) {
            System.out.println(item);
        }
    }
    
    // permite añadir nuevo item al catálogo
    private static void anadirItem() {
        System.out.print("id: ");
        String id = sc.nextLine();
        
        // verifica que el id no exista ya
        if (buscarPorId(id) != null) {
            System.out.println("ese id ya existe");
            return;
        }
        
        System.out.print("título: ");
        String titulo = sc.nextLine();
        
        System.out.print("tipo (1=libro, 2=revista, 3=dvd): ");
        int tipo = Integer.parseInt(sc.nextLine());
        
        ItemBiblioteca item = null;
        // crea el tipo de item correcto según elección
        switch(tipo) {
            case 1:
                System.out.print("autor: ");
                item = new Libro(id, titulo, sc.nextLine());
                break;
            case 2:
                System.out.print("número edición: ");
                item = new Revista(id, titulo, Integer.parseInt(sc.nextLine()));
                break;
            case 3:
                System.out.print("director: ");
                item = new DVD(id, titulo, sc.nextLine());
                break;
            default:
                System.out.println("tipo incorrecto");
                return;
        }
        // añade el nuevo item a la lista
        catalogo.add(item);
        System.out.println("item añadido ok");
    }
    
    // permite cambiar el título de un item existente
    private static void modificarTitulo() {
        System.out.print("id: ");
        String id = sc.nextLine();
        
        // busca el item en el catálogo
        ItemBiblioteca item = buscarPorId(id);
        if (item != null) {
            // si existe, pide nuevo título y lo cambia
            System.out.print("nuevo título: ");
            item.setTitulo(sc.nextLine());
            System.out.println("título cambiado");
        } else {
            System.out.println("item no encontrado");
        }
    }
    
    // presta un item si está disponible
    private static void prestarItem() {
        System.out.print("id: ");
        String id = sc.nextLine();
        
        ItemBiblioteca item = buscarPorId(id);
        if (item != null && !item.isPrestado()) {
            // verifica que existe y está disponible
            item.prestar();
            // informa días máximos de préstamo
            System.out.println("tienes " + item.getDiasMaximosPrestamo() + " días");
        } else if (item != null) {
            System.out.println("ya está prestado");
        } else {
            System.out.println("no encontrado");
        }
    }
    
    // devuelve item prestado y calcula multa si hay retraso
    private static void devolverItem() {
        System.out.print("id: ");
        String id = sc.nextLine();
        
        ItemBiblioteca item = buscarPorId(id);
        if (item != null && item.isPrestado()) {
            // verifica que existe y está prestado
            item.devolver();
            
            // pregunta días de retraso
            System.out.print("días de retraso (0=no): ");
            int dias = Integer.parseInt(sc.nextLine());
            
            if (dias > 0) {
                // calcula multa según tipo de item
                double multa = item.calcularMulta(dias);
                System.out.printf("multa: %.2f euros (%d días)\n", multa, dias);
            }
        } else if (item != null) {
            System.out.println("no estaba prestado");
        } else {
            System.out.println("no encontrado");
        }
    }
    
    // busca item específico por su id único
    private static ItemBiblioteca buscarPorId(String id) {
        // recorre todo el catálogo buscando coincidencia
        for (ItemBiblioteca item : catalogo) {
            if (item.getId().equals(id)) {
                return item;  // devuelve item encontrado
            }
        }
        return null;  // no se encontró
    }
}
