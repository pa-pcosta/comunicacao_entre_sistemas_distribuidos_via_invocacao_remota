package Server;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import Interface.iCalculadora;

public class Servidor extends UnicastRemoteObject implements iCalculadora {
    public Servidor() throws Exception {}

    @Override
    public double somar(double a, double b) {
        System.out.println("Cliente invocou: somar(" + a + ", " + b + ")");
        return a + b;
    }

    @Override
    public double subtrair(double a, double b) {
        System.out.println("Cliente invocou: subtrair(" + a + ", " + b + ")");
        return a - b;
    }

    @Override
    public double multiplicar(double a, double b) {
        System.out.println("Cliente invocou: multiplicar(" + a + ", " + b + ")");
        return a * b;
    }

    @Override
    public double dividir(double a, double b) {
        System.out.println("Cliente invocou: dividir(" + a + ", " + b + ")");
        if (b == 0) throw new ArithmeticException("Divisão por zero!");
        return a / b;
    }

    public static void main(String[] args) {
        try {
            Servidor obj = new Servidor();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("CalculadoraService", obj);
            System.out.println("Servidor RMI ativo na porta 1099...");
        } catch (Exception e) {
            System.err.println("Erro no servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }
}