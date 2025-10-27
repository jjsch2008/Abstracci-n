public class Cuadrado extends Cuadrilatero {

    public Cuadrado(double lado) {
        super("Cuadrado", lado, lado);
    }

    @Override
    public double calcularArea() {
        return getBase() * getAltura(); // base == altura == lado
    }
}
