import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    //Autores
    //Autor1: Granja Eduardo
    //Autor2: Altamirano Brandon

    private JTabbedPane tabbedPane1;
    private JPanel panel1;
    private JList lstProductos;
    private JSpinner spiID;
    private JTextField txtNombre;
    private JComboBox cboCategoria;
    private JTextField txtCantidad;
    private JButton btnEditar;
    private JList lstProductos1;
    private JButton btnOrdenarCantCat;
    private JButton btnOrdenarID1;
    private JButton btnBuscarMaxStock;
    private JComboBox cboCategoria1;
    private JButton btnOrdenarID;

    private InventarioProductos inventario = new InventarioProductos();

    public void llenarInventario(){
        DefaultListModel dlm = new DefaultListModel<>();
        for(Producto p:inventario.getProductos()){
            dlm.addElement(p);
        }
        lstProductos.setModel(dlm);
        lstProductos1.setModel(dlm);
    }

    public Ventana() {
        llenarInventario();
        btnOrdenarID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inventario.ordenarPorID();
                llenarInventario();
            }
        });

        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(spiID.getValue().toString());
                String nombre = txtNombre.getText();
                String categoria = cboCategoria.getSelectedItem().toString();
                int cantidad = Integer.parseInt(txtCantidad.getText());
                Producto editado = new Producto(id, nombre, categoria, cantidad);
                inventario.buscarEditar(id, editado);
                JOptionPane.showMessageDialog(null, "Se han actualizado los datos del Producto");
                llenarInventario();
            }
        });

        btnOrdenarID1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inventario.ordenarPorID();
                llenarInventario();
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
