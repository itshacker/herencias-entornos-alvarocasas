// representa un dvd de película
class DVD extends ItemBiblioteca {
    
    // recibe id, título y director, pasa id+título al padre
    public DVD(String id, String titulo, String director) {
        super(id, titulo);
        // director se guarda pero no se usa
    }
    
    // multa de dvd: 2.00 euros por cada día 
    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 2.00;
    }
    
    // los dvds solo se prestan 3 días
    @Override
    public int getDiasMaximosPrestamo() {
        return 3;
    }
    
    // añade dvd delante del texto que ve el usuario
    @Override
    public String toString() {
        return "dvd " + super.toString();
    }
}
