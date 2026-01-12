import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos ingredientes consumió? ");
        int n = sc.nextInt();

        double totalCalorias = 0.0;

        for (int i = 0; i < n; i++) {
            System.out.println("\nIngrediente " + (i + 1));

            System.out.print("Gramos: ");
            double gramos = sc.nextDouble();

            System.out.print("Tipo (1: Proteína, 2: Carbohidrato, 3: Grasa): ");
            int tipo = sc.nextInt();

            if (tipo < 1 || tipo > 3) {
                System.out.println("Tipo inválido. Se omitirá este ingrediente.");
                continue;
            }

            totalCalorias += calcularCalorias(gramos, tipo);
        }

        System.out.println("\nTotal Calorías: " + totalCalorias);
        System.out.println("Estado: " + (totalCalorias < 800 ? "Aceptable" : "No aceptable"));

        sc.close();
    }

    public static double calcularCalorias(double gramos, int tipo) {
        return (tipo == 3) ? gramos * 9 : gramos * 4;
    }
}
