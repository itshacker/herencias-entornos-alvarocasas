// representa un libro específico de la mediateca
class Libro extends ItemBiblioteca {
    
    // recibe id, título y autor, pasa id+título 
    public Libro(String id, String titulo, String autor) {
        super(id, titulo);
        // autor se guarda pero no se usa 
    }
    
    // multa de libro: 0.50 euros por cada día de retraso
    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 0.50;
    }
    
    // los libros se prestan máximo 14 días
    @Override
    public int getDiasMaximosPrestamo() {
        return 14;
    }
    
    // añade libro delante del texto para que lo vea el usuario
    @Override
    public String toString() {
        return "libro " + super.toString();
    }
}
