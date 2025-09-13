import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Solicitar base y altura
        try (Scanner scanner = new Scanner(System.in)) {
            // Solicitar base y altura
            System.out.print("Ingrese la base del triángulo: ");
            double base = scanner.nextDouble();
            
            System.out.print("Ingrese la altura del triángulo: ");
            double altura = scanner.nextDouble();
            
            // Medir el tiempo de ejecución en milisegundos
            // long startTime = System.currentTimeMillis();
            double area = (base * altura) / 2;
            //  long endTime = System.currentTimeMillis();
            
            // Mostrar resultados
            System.out.println("El área del triángulo es: " + area);
            // System.out.println("Tiempo de ejecución: " + (endTime - startTime) + " milisegundos");
        }
    }
}
