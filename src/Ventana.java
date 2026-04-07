import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel panel;
    private JTextField txtNumero;
    private JComboBox cboPlato;
    private JButton btnRegistrar;
    private JTextArea txtPedidos;
    private JSpinner spiCantidad;
    private JButton enviarPedidoButton;
    private JTextArea txtConcluidos;
    private JButton AumentarPlato;
    private Cola pedidos=new Cola();
    private Cola culminados=new Cola();
    private int contador=1;

    public Ventana() {
        txtNumero.setText("Orden No.  " + contador);
        SpinnerNumberModel snm=new SpinnerNumberModel(1,1,20,1);
        spiCantidad.setModel(snm);

        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String plato=cboPlato.getSelectedItem().toString();
                int cantidad=Integer.parseInt( spiCantidad.getValue().toString());
                Pedido obj=new Pedido(txtNumero.getText(),plato,cantidad);
                pedidos.encolar(obj);
                JOptionPane.showMessageDialog(null,"Pedido Registrado");

                txtPedidos.setText(pedidos.mostrarElementos());
                txtNumero.setText("Orden No.  " + (++contador));
            }
        });
        enviarPedidoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Pedido primero = pedidos.verPrimero();

                    if (!primero.estaCompleto()) {
                        JOptionPane.showMessageDialog(null,
                                "No puedes enviar el pedido. Faltan completar platos.");
                        return;
                    }

                    Pedido atendido = pedidos.desencolar();
                    culminados.encolar(atendido);

                    txtPedidos.setText(pedidos.mostrarElementos());
                    txtConcluidos.setText(culminados.mostrarElementos());

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });
        AumentarPlato.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Pedido primero = pedidos.verPrimero();

                    if (primero.estaCompleto()) {
                        JOptionPane.showMessageDialog(null,
                                "Este pedido ya está completo.");
                        return;
                    }

                    primero.aumentarPlato();

                    txtPedidos.setText(pedidos.mostrarElementos());

                    if (primero.estaCompleto()) {
                        JOptionPane.showMessageDialog(null,
                                "Pedido completo. Ahora ya puedes enviarlo.");
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "Plato aumentado. Van "
                                        + primero.getPlatosCompletados() + " de "
                                        + primero.getCantidad());
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
