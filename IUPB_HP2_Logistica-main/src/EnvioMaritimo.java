

public class EnvioMaritimo extends Envio {
    private double tarifaBaseKm = 800;  // económico por km
    private double recargoPeso = 1000;  // recargo menor
    private final double velocidadKmH = 25; // velocidad típica marítima

    public EnvioMaritimo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return (getDistancia() * tarifaBaseKm) + (getPeso() * recargoPeso);
    }
}