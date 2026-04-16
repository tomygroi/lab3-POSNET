public class TarjetaDeCredito {
    private String nombreBanco;
    private String numeroTarjeta;
    private double saldo;
    private EntidadFinanciera entidadFinanciera;
    private Titular titular;

    public TarjetaDeCredito(String nombreBanco, String numeroTarjeta, double saldo, EntidadFinanciera entidadFinanciera, Titular titular) {
        this.nombreBanco = nombreBanco;
        this.numeroTarjeta = numeroTarjeta;
        this.saldo = saldo;
        this.entidadFinanciera = entidadFinanciera;
        this.titular = titular;
    }

    public boolean tieneSaldo(double monto) {
        return saldo >= monto;
    }

    public void descontar(double monto) {
        saldo -= monto;
    }

    public String nombreTitular() {
        return titular.getNombre() + " " + titular.getApellido();
    }
}