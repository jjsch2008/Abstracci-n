public class TrianguloIsosceles extends Triangulo {

    public TrianguloIsosceles(double base, double altura) {
        super("Triángulo Isósceles", base, altura);
    }

    @Override
    public double calcularArea() {
        return (getBase() * getAltura()) / 2.0;
    }
}
