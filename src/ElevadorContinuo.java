public class ElevadorContinuo {

    public static void main(String[] args) {

        double posicion = 3.0;   // piso 1 (3 metros)
        double destino = 15.0;   // piso 5 (15 metros)
        double velocidad = 1.0;  // metros por segundo
        double tiempo = 0.0;

        System.out.println("Movimiento del elevador:");

        while (posicion < destino) {
            posicion = posicion + velocidad;
            tiempo = tiempo + 1;

            System.out.println("Tiempo: " + tiempo +
                    "s | Posición: " + posicion + " m");
        }

        System.out.println("Llegó al destino.");
    }
}
