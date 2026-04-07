import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pedido {
    private String numero;
    private String plato;
    private int cantidad;
    private LocalDateTime fecha;
    private int platosCompletados;

    public Pedido(String numero, String plato, int cantidad) {
        this.numero = numero;
        this.plato = plato;
        this.cantidad = cantidad;
        this.platosCompletados = 0;
        fecha = LocalDateTime.now();
    }

    // Getter fecha formateada
    public String getFecha() {
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }

    // Getters necesarios
    public int getCantidad() {
        return cantidad;
    }

    public int getPlatosCompletados() {
        return platosCompletados;
    }

    public String getNumero() {
        return numero;
    }

    public String getPlato() {
        return plato;
    }

    //  Método para aumentar plato
    public void aumentarPlato() {
        if (platosCompletados < cantidad) {
            platosCompletados++;
        }
    }

    //  Verifica si ya está completo
    public boolean estaCompleto() {
        return platosCompletados == cantidad;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "numero='" + numero + '\'' +
                ", plato='" + plato + '\'' +
                ", cantidad=" + cantidad +
                ", completados=" + platosCompletados +
                ", fecha=" + getFecha() +
                "}\n";
    }
}