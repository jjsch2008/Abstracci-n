public class TrianguloEquilatero extends Triangulo {

    public TrianguloEquilatero(double lado) {
        // para equilibrado usamos base = lado, altura calculada por fórmula (√3/2 * lado)
        super("Triángulo Equilátero", lado, (Math.sqrt(3) / 2.0) * lado);
    }

    @Override
    public double calcularArea() {
        // (base * altura) / 2
        return (getBase() * getAltura()) / 2.0;
    }
}
