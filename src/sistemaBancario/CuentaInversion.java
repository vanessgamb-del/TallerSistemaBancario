package sistemaBancario;

public class CuentaInversion extends CuentaBancaria{
    
        private double tasaAnual;
        private int plazoMeses;
        private double penalizacionRetiroAnticipado;

        // Constructor completo
        public CuentaInversion(String numeroCuenta, String titular, double saldo, double tasaAnual, int plazoMeses, double penalizacionRetiroAnticipado) {
            super(numeroCuenta, titular, saldo);
            this.tasaAnual = tasaAnual;
            this.plazoMeses = plazoMeses;
            this.penalizacionRetiroAnticipado = penalizacionRetiroAnticipado;
        }

        @Override
        public String describir() {
            return super.describir() + " | Plazo: " + plazoMeses + " meses - Tasa anual: [" + tasaAnual + "]%";
        }

        // Sobreescritura
        @Override
        public double calcularComision() {
            return penalizacionRetiroAnticipado;
        }

        // SOBRECARGA
        public double calcularComision(int mesesTranscurridos) {
            if (mesesTranscurridos >= plazoMeses) {
                return 0.0; // Ya cumplió el plazo, no hay multa
            } else {
                return penalizacionRetiroAnticipado; // Retiro antes de tiempo
            }
        }

        @Override
        public void realizarRetiro(double monto) {
            // Siempre descuenta la penalización más el monto
            double total = monto + calcularComision();
            setSaldo(getSaldo() - total);
            System.out.println("Retiro realizado. Se aplicó una penalización de $" + calcularComision());
        }

}
