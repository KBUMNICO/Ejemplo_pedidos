import java.util.LinkedList;
import java.util.Queue;

public class Cola {
    private Queue<Pedido> cola;

    public Cola(){
        cola = new LinkedList<Pedido>();
    }

    public void encolar(Pedido x) {
        cola.add(x);
        // cola.offer(x);
    }

    public Pedido desencolar() throws Exception {
        if (cola.isEmpty())
            throw new Exception("No hay elementos");
        else
            return cola.poll(); // Extrae elemento inicial
        // return cola.remove();
    }

    public Pedido frente() throws Exception {
        if (cola.isEmpty())
            throw new Exception("No hay elementos");
        return cola.peek();
    }

    // 🔥 NUEVO MÉTODO (sin afectar lo demás)
    public Pedido verPrimero() throws Exception {
        return frente(); // reutilizamos tu método existente
    }

    public String mostrarElementos(){
        StringBuilder sb = new StringBuilder();
        for (Pedido p : cola){
            sb.append(p.toString());
        }
        return sb.toString().length() != 0 ? sb.toString() : "No hay elementos";
    }
}