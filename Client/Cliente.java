package Client;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;
import Interface.iCalculadora;

public class Cliente {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            String ipServidor = (args.length > 0) ? args[0] : "localhost";
            Registry registry = LocateRegistry.getRegistry(ipServidor, 1099);
            iCalculadora calc = (iCalculadora) registry.lookup("CalculadoraService");

            while (true) {
                System.out.print("Operação (somar, subtrair, multiplicar, dividir) ou 'sair': ");
                String op = sc.nextLine().trim().toLowerCase();
                if (op.equals("sair")) break;
                if (!(op.equals("somar") || op.equals("subtrair") || op.equals("multiplicar") || op.equals("dividir"))) {
                    System.out.println("Operação inválida.");
                    continue;
                }
                System.out.print("Primeiro número: ");
                double a = Double.parseDouble(sc.nextLine());
                System.out.print("Segundo número: ");
                double b = Double.parseDouble(sc.nextLine());
                double resultado = 0;
                try {
                    switch(op) {
                        case "somar": resultado = calc.somar(a, b); break;
                        case "subtrair": resultado = calc.subtrair(a, b); break;
                        case "multiplicar": resultado = calc.multiplicar(a, b); break;
                        case "dividir": resultado = calc.dividir(a, b); break;
                    }
                    System.out.println("Resultado: " + resultado);
                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }
            System.out.println("Cliente encerrado.");
        } catch (Exception e) {
            System.err.println("Erro no cliente: " + e.getMessage());
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }
}