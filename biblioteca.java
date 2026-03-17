// clase base para todos los items de la mediateca (libros, dvds, revistas)
// no se puede crear directamente, solo hereda
abstract class ItemBiblioteca {
    private String id;        // identificador único tipo L001, D001
    private String titulo;    // nombre del libro o película
    private boolean estadoPrestado;  // false=disponible, true=prestado
    
    // constructor básico, inicializa id, título y disponible
    public ItemBiblioteca(String id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.estadoPrestado = false;
    }
    
    // métodos para acceder a los datos privados
    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    
    // permite cambiar el título más tarde
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    // consulta si está prestado o disponible
    public boolean isPrestado() { return estadoPrestado; }
    
    // cambia estado a prestado si está disponible
    public void prestar() {
        if (!estadoPrestado) {
            estadoPrestado = true;
            System.out.println("item prestado correctamente");
        } else {
            System.out.println("este item ya está prestado");
        }
    }
    
    // cambia estado a disponible si estaba prestado
    public void devolver() {
        if (estadoPrestado) {
            estadoPrestado = false;
            System.out.println("item devuelto correctamente");
        } else {
            System.out.println("este item no estaba prestado");
        }
    }
    
    // cada tipo de item calcula multa diferente
    public abstract double calcularMulta(int diasRetraso);
    
    // cada tipo tiene días máximos diferentes
    public abstract int getDiasMaximosPrestamo();
    
    // formato para mostrar en pantalla
    @Override
    public String toString() {
        String estado = estadoPrestado ? "prestado" : "disponible";
        return "[id: " + id + "] " + titulo + " - " + estado;
    }
}
