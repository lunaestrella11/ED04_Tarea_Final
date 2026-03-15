package cuentas;

/**
 * Clase que representa una cuenta bancaria.
 * Permite consultar el estado, ingresar y retirar dinero de la cuenta.
 * * @author Alberto
 * @version 1.0
 * @since 2026
 */
public class CCuenta {

    /** Nombre del titular de la cuenta */
    private String nombre;
    /** Identificador de la cuenta bancaria */
    private String cuenta;
    /** Saldo actual disponible en la cuenta */
    private double saldo;
    /** Tipo de interés aplicado a la cuenta */
    private double tipoInterés;

    /**
     * Constructor por defecto de la clase CCuenta.
     */
    public CCuenta() {
    }

    /**
     * Constructor con parámetros para inicializar una cuenta bancaria.
     *
     * @param nom Nombre del titular de la cuenta
     * @param cue Identificador o número de la cuenta
     * @param sal Saldo inicial de la cuenta
     * @param tipo Tipo de interés a aplicar
     */
    public CCuenta(String nom, String cue, double sal, double tipo) {
        nombre = nom;
        cuenta = cue;
        saldo = sal;
        tipoInterés = tipo;
    }

    /**
     * Obtiene el saldo actual de la cuenta.
     *
     * @return El saldo disponible (double)
     */
    public double estado() {
        return getSaldo();
    }

    /**
     * Ingresa una cantidad de dinero en la cuenta bancaria.
     *
     * @param cantidad La cantidad de dinero a ingresar
     * @throws Exception Si la cantidad introducida es negativa
     */
    public void ingresar(double cantidad) throws Exception {
        if (cantidad < 0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        setSaldo(getSaldo() + cantidad);
    }

    /**
     * Retira una cantidad de dinero de la cuenta bancaria.
     *
     * @param cantidad La cantidad de dinero a retirar
     * @throws Exception Si la cantidad es negativa o si no hay suficiente saldo
     */
    public void retirar(double cantidad) throws Exception {
        if (cantidad <= 0)
            throw new Exception("No se puede retirar una cantidad negativa");
        if (estado() < cantidad)
            throw new Exception("No se hay suficiente saldo");
        setSaldo(getSaldo() - cantidad);
    }

    /* ---------------------------------------------------------
     * MÉTODOS GETTER Y SETTER (Encapsulamiento de atributos)
     * ---------------------------------------------------------*/

    /**
     * Obtiene el nombre del titular.
     * @return El nombre del titular
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del titular.
     * @param nombre El nombre a establecer
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el número de cuenta.
     * @return El número de cuenta
     */
    public String getCuenta() {
        return cuenta;
    }

    /**
     * Establece el número de cuenta.
     * @param cuenta El número de cuenta a establecer
     */
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    /**
     * Obtiene el saldo de la cuenta.
     * @return El saldo actual
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Establece el saldo de la cuenta.
     * @param saldo El saldo a establecer
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /**
     * Obtiene el tipo de interés de la cuenta.
     * @return El tipo de interés
     */
    public double getTipoInterés() {
        return tipoInterés;
    }

    /**
     * Establece el tipo de interés de la cuenta.
     * @param tipoInterés El tipo de interés a establecer
     */
    public void setTipoInterés(double tipoInterés) {
        this.tipoInterés = tipoInterés;
    }
}
