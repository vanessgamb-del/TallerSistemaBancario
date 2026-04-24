package sistemaBancario;

public class Main {
    public static void main(String[] args) {
        CuentaBancaria ahorros = new CuentaAhorros("AV-111", "Angie Gamboa", 1000000.0, 2.5, 50000.0);
        CuentaBancaria corriente = new CuentaCorriente("HM-777", "Orígenes Colombia", 500000.0, 5000.0, 200000.0);
        CuentaBancaria inversion = new CuentaInversion("CE-333", "Inversiones Futuro", 2000000.0, 10.0, 12, 50000.0);

        ////////
        System.out.println(ahorros.describir());
        System.out.println(corriente.describir());
        System.out.println(inversion.describir());

        ///////////
        System.out.println("Comisión Ahorros: " + ahorros.calcularComision());
        System.out.println("Comisión Corriente: " + corriente.calcularComision());
        System.out.println("Comisión Inversión: " + inversion.calcularComision());

        //////////////////////////////
        ahorros.realizarRetiro(500000.0);
        corriente.realizarRetiro(500000.0);
        inversion.realizarRetiro(500000.0);
        //
        System.out.println("Saldo final Ahorros: " + ahorros.getSaldo());
        System.out.println("Saldo final Corriente: " + corriente.getSaldo());
        System.out.println("Saldo final Inversión: " + inversion.getSaldo());
    }
}
