package sistemaBancario;


public class CuentaBancaria {

    private String numeroCuenta;
    private String titular;
    private double saldo;
//sin parametros
    public CuentaBancaria() {
    }
//Con parametros
    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    // los get y los set
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    
    //////////////////////////////////
    protected void setSaldo(double nuevoSaldo) {
        this.saldo = nuevoSaldo;
    }


    public String describir() {
        return "Cuenta: [" + numeroCuenta + "] / Titular: [" + titular + "] / Saldo: $" + saldo;
    }


    public double calcularComision() {
        return 0.0;
    }

    public void realizarRetiro(double monto) {
        double saldoRestante = saldo - monto;
        setSaldo(saldoRestante);
    }
}

