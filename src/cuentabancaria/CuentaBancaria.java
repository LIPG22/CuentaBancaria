package cuentabancaria;

import java.util.*;

public class CuentaBancaria {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opc;
        double cantidad;
        CuentaBanco nuevCuenta = new CuentaBanco("Liam", 100);
        System.out.println("-- BIENVENIDO AL BANCO --");
        do {
            System.out.println("Que operacion desea realizar?\n"
                    + "                 1.- Depositar\n"
                    + "                 2.- Retirar\n"
                    + "                 3.- Mostrar informacion\n"
                    + "                 4.- Cambiar nombre del titular\n"
                    + "                 5.- Salir");
            opc = sc.nextInt();
            sc.nextLine();
            switch (opc) {
                case 1:
                    System.out.println("INGRESA LA CANTIDAD A DEPOSITAR: ");
                    cantidad = sc.nextDouble();
                    nuevCuenta.depositar(cantidad);
                    break;
                case 2:
                    System.out.println("INGRESA LA CANTIDAD A RETIRAR: ");
                    cantidad = sc.nextDouble();
                    nuevCuenta.retirar(cantidad);
                    break;
                case 3:
                    nuevCuenta.mostrarInformacion();
                    break;
                case 4:
                    System.out.println("INGRESE EL NUEVO NOMBRE: ");
                    String nuevoTitular = sc.nextLine();
                    nuevCuenta.setTitular(nuevoTitular);
                    System.out.println("NOMBRE ACTUALIZADO");
                    break;
                case 5:
                    System.out.println("Adios");
                    break;
                default:
                    System.out.println("Escoja una opcion valida!");
            }
        } while (opc != 5);
        sc.close();
    }
}
//Clase banco
class CuentaBanco {

    private String titular;
    private double saldo;

    public CuentaBanco(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public double depositar(double cantidad) {
        if (cantidad > 0) {
            saldo = saldo + cantidad;
            System.out.println("DEPOSITO REALIZADO");
        } else {
            System.out.println("NO SE PERMITEN CANTIDADES NEGATIVAS");
        }
        return saldo;
    }

    public double retirar(double cantidad) {
        if (cantidad > 0 && saldo >= cantidad) {
            saldo = saldo - cantidad;
            System.out.println("RETIRO EXITOSO");
        } else {
            System.out.println("NO SE PERMITEN CANTIDAD NEGATIVAS/SALDO INSUFICIENTE");
        }
        return saldo;
    }

    public void mostrarInformacion() {
        System.out.println(titular + " su saldo actual es de: " + saldo);
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setTitular(String nuevoTitular) {
        this.titular = nuevoTitular;
    }

}
