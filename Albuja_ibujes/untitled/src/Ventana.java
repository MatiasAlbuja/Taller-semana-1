import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Stack;

public class Ventana {
    private JTextArea txtComprar;
    private JButton btnComprar;
    private JTextField txtcedula;
    private JComboBox cmbpelicula;
    private JSpinner spnEntrada;
    private JTextArea txtVentasTotales;
    private JLabel lblCedula;
    private JPanel principal;
    private JButton btnVentas;
    private Stack<Cliente> clientes = new Stack<>();
    private int naruto = 17;
    private  int piratas = 17;
    private int antman = 17 ;
    private int enaruto;
    private  int epiratas ;
    private int eantman  ;

    public Ventana() {
        btnComprar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String cedula = txtcedula.getText();

                // 🔹 Validar si la cédula ya existe
                boolean existe = false;
                for (Cliente o : clientes) {
                    if (o.getCedula().equals(cedula)) {
                        existe = true;
                        break;
                    }
                }

                if (existe) {
                    txtComprar.setText("No se puede comprar más entradas con la misma cédula.\n");
                } else {
                    int total = (int) spnEntrada.getValue() * 5;
                    Cliente c = new Cliente(
                            cedula,
                            total,
                            (String) cmbpelicula.getSelectedItem(),
                            (Integer) spnEntrada.getValue()
                    );
                    clientes.push(c);

                    for (Cliente cliente : clientes) {
                        txtComprar.append(cliente.toString() + "\n");
                    }
                    if ( cmbpelicula.getSelectedIndex() == 0 ){
                        antman = antman-c.getEntradas();
                        if (antman<=0){
                             txtComprar.setText("No hay mas butacas para esta pelicula ");
                        }else {
                            eantman = eantman + c.getEntradas();
                        }
                    }
                    if ( cmbpelicula.getSelectedIndex() == 1 ){
                        naruto = naruto-c.getEntradas();
                        if (naruto<=0){
                            txtComprar.setText("No hay mas butacas para esta pelicula ");
                        } else {
                            enaruto = enaruto + c.getEntradas();
                        }
                    }
                    if ( cmbpelicula.getSelectedIndex() == 2 ){
                        piratas = piratas-c.getEntradas();
                        if (piratas<=0){
                            txtComprar.setText("No hay mas butacas para esta pelicula ");
                        }else {
                            epiratas = epiratas + c.getEntradas();
                        }
                    }
                }
            }

        });

        spnEntrada.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                int valor = (int) spnEntrada.getValue();

                if (valor < 0) {
                    spnEntrada.setValue(0);
                } else if (valor > 5) {
                    spnEntrada.setValue(5);
                }
            }
        });

        btnVentas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtVentasTotales.setText("entradas vendidas para naruto : " + enaruto + "\n"
                        + "entradas vendidas para antman : " + eantman +"\n"+
                        "entradas vendidas para Piratas : " + epiratas +"\n");
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
