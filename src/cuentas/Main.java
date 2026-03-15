package cuentas;

public class Main {

    public static void main(String[] args) {
        // Cambio de nombre de la variable 'miCuenta' por 'cuenta1'
        CCuenta cuenta1;
        double saldoActual;

        cuenta1 = new CCuenta("Antonio López","1000-2365-85-1230456789",2500,0);
        saldoActual = cuenta1.estado();
        System.out.println("El saldo actual es " + saldoActual);

        // Llamada al nuevo método operativa_cuenta
        // Se añade el parámetro de tipo float
        operativa_cuenta(cuenta1, 0.0f);
    }

    /**
     * Método que engloba las operaciones de la cuenta
     * * @param cuenta1 Objeto de tipo CCuenta sobre el que se opera
     * @param cantidad Nuevo parámetro de tipo float
     */
    public static void operativa_cuenta(CCuenta cuenta1, float cantidad) {
        try {
            cuenta1.retirar(2300);
        } catch (Exception e) {
            System.out.print("Fallo al retirar");
        }
        
        try {
            System.out.println("Ingreso en cuenta");
            cuenta1.ingresar(695);
        } catch (Exception e) {
            System.out.print("Fallo al ingresar");
        }
    }
}