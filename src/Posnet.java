public class Posnet {

    private static final double RECARGO_POR_CUOTA = 0.03;
    private static final int MIN_CUOTAS = 1;
    private static final int MAX_CUOTAS = 6;

    public Ticket efectuarPago(TarjetaDeCredito tarjeta, double monto, int cuotas) {

        if (!datosValidos(tarjeta, monto, cuotas)) {
            return null;
        }

        double montoFinal = monto + recargoCuotas(monto, cuotas);

        if (!tarjeta.tieneSaldo(montoFinal)) {
            return null;
        }

        tarjeta.descontar(montoFinal);

        double montoPorCuota = montoFinal / cuotas;

        String[] nombreApellido = tarjeta.nombreTitular().split(" ");

        return new Ticket(
                nombreApellido[0],
                nombreApellido[1],
                montoFinal,
                montoPorCuota
        );
    }

    private boolean datosValidos(TarjetaDeCredito tarjeta, double monto, int cuotas) {
        return tarjeta != null && monto > 0 && cuotas >= MIN_CUOTAS && cuotas <= MAX_CUOTAS;
    }

    private double recargoCuotas(double monto, int cuotas) {
        if (cuotas == 1) return 0;

        int cuotasExtra = cuotas - 1;
        return monto * RECARGO_POR_CUOTA * cuotasExtra;
    }
}