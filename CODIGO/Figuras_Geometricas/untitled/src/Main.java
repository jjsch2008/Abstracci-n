import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Cálculo de áreas ---");
        System.out.println("1. Círculo");
        System.out.println("2. Cuadrado");
        System.out.println("3. Rectángulo");
        System.out.println("4. Triángulo equilátero");
        System.out.println("5. Triángulo isósceles");
        System.out.print("Elige una opción: ");
        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.print("Radio: ");
                double radio = sc.nextDouble();
                Circulo c = new Circulo(radio);
                System.out.println("Área: " + c.calcularArea());
                break;
            case 2:
                System.out.print("Lado: ");
                double lado = sc.nextDouble();
                Cuadrado cuad = new Cuadrado(lado);
                System.out.println("Área: " + cuad.calcularArea());
                break;
            case 3:
                System.out.print("Base: ");
                double baseR = sc.nextDouble();
                System.out.print("Altura: ");
                double alturaR = sc.nextDouble();
                Rectangulo r = new Rectangulo(baseR, alturaR);
                System.out.println("Área: " + r.calcularArea());
                break;
            case 4:
                System.out.print("Lado: ");
                double ladoT = sc.nextDouble();
                TrianguloEquilatero te = new TrianguloEquilatero(ladoT);
                System.out.println("Área: " + te.calcularArea());
                break;
            case 5:
                System.out.print("Base: ");
                double baseTi = sc.nextDouble();
                System.out.print("Altura: ");
                double alturaTi = sc.nextDouble();
                TrianguloIsosceles ti = new TrianguloIsosceles(baseTi, alturaTi);
                System.out.println("Área: " + ti.calcularArea());
                break;
            default:
                System.out.println("Opción no válida.");
        }

        sc.close();
    }
}
