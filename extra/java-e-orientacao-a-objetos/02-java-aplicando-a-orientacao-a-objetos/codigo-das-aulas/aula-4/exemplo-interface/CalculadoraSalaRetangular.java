public class CalculadoraSalaRetangular implements CalculoGeometrico {
    private double lado;
    private double base;

    public double getLado() {
        return lado;
    }
    private void setLado(double lado) {
        if (lado <= 0) {
           throw new IllegalArgumentException("Lado não pode ser menor ou igual a zero");
        } else{
            this.lado = lado;
        }
    }
    public double getBase() {
        return base;
    }
    private void setBase(double base) {
        if (base <= 0) {
            throw new IllegalArgumentException("Base não pode ser menor ou igual a zero");
        } else{
            this.base = base;
        }
    }
    public CalculadoraSalaRetangular(double base, double lado) {
    setBase(base);
    setLado(lado);
    }
    
    @Override 
    public double calcularArea() {
        return getBase() * getLado();
    }

    @Override 
    public double calcularPerimetro() {
        return  (2 * getBase()) + (2 * getLado());
    }
    
}
