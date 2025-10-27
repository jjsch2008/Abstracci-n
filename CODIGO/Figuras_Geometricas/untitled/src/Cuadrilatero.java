public abstract class Cuadrilatero extends FiguraGeometrica {
    private double base;
    private double altura;

    public Cuadrilatero(String nombre, double base, double altura) {
        super(nombre);
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }
}
