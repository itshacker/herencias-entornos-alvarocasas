// representa una revista con número de edición
class Revista extends ItemBiblioteca {
    private int numeroEdicion;  // nº específico de esta revista
    
    // guarda también el número de edición
    public Revista(String id, String titulo, int numeroEdicion) {
        super(id, titulo);
        this.numeroEdicion = numeroEdicion;
    }
    
    // multa de revista: 1.00 euro por día de retraso
    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 1.00;
    }
    
    // las revistas se prestan máximo 7 días
    @Override
    public int getDiasMaximosPrestamo() {
        return 7;
    }
    
    // muestra también el número de edición
    @Override
    public String toString() {
        return "revista " + super.toString() + " (ed." + numeroEdicion + ")";
    }
}
