public class Main {
    public static void main(String[] args) {

        Titular titular = new Titular(
                "12345678", //<-- DNI
                "Tomas", // <-- NOMBRE
                "Groishman", //<-- APELLIDO
                "1122334455", // <-- TELEFONO
                "tomas@mail.com" // <-- MAIL
        );

        TarjetaDeCredito tarjeta = new TarjetaDeCredito(
                "Banco Galicia", // <-- NOMBRE BANCO
                "1234-5678-9012-3456", // <-- NUMERO DE TARJETA
                15000, // <-- SALDO
                EntidadFinanciera.VISA,
                titular
        );

        Posnet posnet = new Posnet();

        Ticket ticket = posnet.efectuarPago(tarjeta, 10000, 5);

        if (ticket != null) {
            return;
        } else {
            System.out.println("Pago rechazado.");
        }
    }
}