package sistemaBancario;

public class CuentaAhorros extends CuentaBancaria {
    private double tasaInteresMensual;
    private double saldoMinimo;


    public CuentaAhorros(String numeroCuenta, String titular, double saldo, double tasaInteresMensual, double saldoMinimo) {
        super(numeroCuenta, titular, saldo);
        this.tasaInteresMensual = tasaInteresMensual;
        this.saldoMinimo = saldoMinimo;
    }


    @Override
    public String describir() {
        return super.describir() + " | Tasa mensual: [" + tasaInteresMensual + "]%";
    }

    // Sobreescritura: Lógica de comisión por saldo mínimo
    @Override
    public double calcularComision() {
        if (getSaldo() < saldoMinimo) {
            return 12000.0;
        } else {
            return 0.0;
        }
    }

    // SOBRECARGA
    public void realizarRetiro(double monto, boolean esUrgente) {
        double comision = 0;
        // Si es urgente y queda bajo el mínimo, calculamos la comisión
        if (esUrgente && (getSaldo() - monto) < saldoMinimo) {
            comision = 12000.0;
            System.out.println("Retiro urgente: Se aplicará comisión de $" + comision + " por saldo bajo el mínimo.");
        }


        setSaldo(getSaldo() - (monto + comision));
    }

    //////
    public double calcularInteresDelMes() {
        return getSaldo() * tasaInteresMensual / 100;
    }
}


