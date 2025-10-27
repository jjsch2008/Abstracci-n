public class Rectangulo extends Cuadrilatero {

    public Rectangulo(double base, double altura) {
        super("Rectángulo", base, altura);
    }

    @Override
    public double calcularArea() {
        return getBase() * getAltura();
    }
}
