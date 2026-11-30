package Proyecto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.Date;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        setTitle("Gestor de Pólizas - Proyecto POO");
        setSize(950, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Clientes", crearPanelClientes());
        pestanas.addTab("Vehículos", crearPanelVehiculos());
        pestanas.addTab("Pólizas", crearPanelPolizas());

        add(pestanas);
    }

    // ---------------- MÓDULO 1: CLIENTES ----------------
    private JPanel crearPanelClientes() {
        ClienteDAO dao = new ClienteDAO();
        JPanel panel = new JPanel(new BorderLayout(8, 8));

        JTextField txtId = new JTextField(5); txtId.setEditable(false);
        JTextField txtNombre = new JTextField(12);
        JTextField txtApellido = new JTextField(12);
        JTextField txtTel = new JTextField(10);
        JTextField txtCorreo = new JTextField(14);
        JTextField txtCalle = new JTextField(12);
        JTextField txtNum = new JTextField(6);
        JTextField txtCol = new JTextField(12);
        JTextField txtCp = new JTextField(6);

        JPanel form = new JPanel(new GridLayout(5, 4, 5, 5));
        form.add(new JLabel("ID:")); form.add(txtId);
        form.add(new JLabel("Nombre:")); form.add(txtNombre);
        form.add(new JLabel("Apellido:")); form.add(txtApellido);
        form.add(new JLabel("Teléfono:")); form.add(txtTel);
        form.add(new JLabel("Correo:")); form.add(txtCorreo);
        form.add(new JLabel("Calle:")); form.add(txtCalle);
        form.add(new JLabel("Núm. Ext:")); form.add(txtNum);
        form.add(new JLabel("Colonia:")); form.add(txtCol);
        form.add(new JLabel("C.P.:")); form.add(txtCp);

        DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID", "Nombre", "Apellido", "Teléfono", "Correo", "Dirección"}, 0
        );
        JTable tabla = new JTable(modelo);

        Runnable cargar = () -> {
            modelo.setRowCount(0);
            for (Cliente c : dao.listar()) {
                modelo.addRow(new Object[]{
                    c.getIdCliente(), c.getNombre(), c.getApellido(),
                    c.getTelefono(), c.getCorreo(), c.direccionCompleta()
                });
            }
        };

        JButton btnAlta = new JButton("Agregar");
        JButton btnMod = new JButton("Modificar");
        JButton btnElim = new JButton("Eliminar");

        btnAlta.addActionListener(e -> {
            Cliente c = new Cliente(0, txtNombre.getText(), txtApellido.getText(), txtTel.getText(),
                    txtCorreo.getText(), txtCalle.getText(), txtNum.getText(), txtCol.getText(), txtCp.getText());
            if (dao.agregar(c)) {
                JOptionPane.showMessageDialog(this, "Cliente guardado");
                cargar.run();
            } else {
                JOptionPane.showMessageDialog(this, "Error al guardar cliente");
            }
        });

        btnMod.addActionListener(e -> {
            if (txtId.getText().isEmpty()) return;
            Cliente c = new Cliente(Integer.parseInt(txtId.getText()), txtNombre.getText(), txtApellido.getText(),
                    txtTel.getText(), txtCorreo.getText(), txtCalle.getText(), txtNum.getText(), txtCol.getText(), txtCp.getText());
            if (dao.modificar(c)) {
                JOptionPane.showMessageDialog(this, "Cliente actualizado");
                cargar.run();
            }
        });

        btnElim.addActionListener(e -> {
            if (txtId.getText().isEmpty()) return;
            if (dao.eliminar(Integer.parseInt(txtId.getText()))) {
                JOptionPane.showMessageDialog(this, "Cliente dado de baja");
                cargar.run();
            }
        });

        tabla.getSelectionModel().addListSelectionListener(e -> {
            int f = tabla.getSelectedRow();
            if (f != -1) {
                Cliente c = dao.listar().get(f);
                txtId.setText(String.valueOf(c.getIdCliente()));
                txtNombre.setText(c.getNombre());
                txtApellido.setText(c.getApellido());
                txtTel.setText(c.getTelefono());
                txtCorreo.setText(c.getCorreo());
                txtCalle.setText(c.getCalle());
                txtNum.setText(c.getNumeroExterior());
                txtCol.setText(c.getColonia());
                txtCp.setText(c.getCodigoPostal());
            }
        });

        JPanel botones = new JPanel();
        botones.add(btnAlta); botones.add(btnMod); botones.add(btnElim);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(form, BorderLayout.CENTER);
        norte.add(botones, BorderLayout.SOUTH);

        panel.add(norte, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        cargar.run();
        return panel;
    }

    // ---------------- MÓDULO 2: VEHÍCULOS ----------------
    private JPanel crearPanelVehiculos() {
        VehiculoDAO dao = new VehiculoDAO();
        JPanel panel = new JPanel(new BorderLayout(8, 8));

        JTextField txtId = new JTextField(5); txtId.setEditable(false);
        JTextField txtIdCliente = new JTextField(6);
        JTextField txtIdModelo = new JTextField(6);
        JTextField txtAnio = new JTextField(6);
        JTextField txtPlaca = new JTextField(10);
        JTextField txtVin = new JTextField(15);

        JPanel form = new JPanel(new GridLayout(3, 4, 5, 5));
        form.add(new JLabel("ID Vehículo:")); form.add(txtId);
        form.add(new JLabel("ID Cliente:")); form.add(txtIdCliente);
        form.add(new JLabel("ID Modelo:")); form.add(txtIdModelo);
        form.add(new JLabel("Año:")); form.add(txtAnio);
        form.add(new JLabel("Placa:")); form.add(txtPlaca);
        form.add(new JLabel("Serie (VIN):")); form.add(txtVin);

        DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID", "ID Cliente", "ID Modelo", "Año", "Placa", "VIN"}, 0
        );
        JTable tabla = new JTable(modelo);

        Runnable cargar = () -> {
            modelo.setRowCount(0);
            for (Vehiculo v : dao.listar()) {
                modelo.addRow(new Object[]{
                    v.getIdVehiculo(), v.getIdCliente(), v.getIdModelo(),
                    v.getAnio(), v.getPlaca(), v.getNumeroSerieVin()
                });
            }
        };

        JButton btnAlta = new JButton("Agregar");
        JButton btnMod = new JButton("Modificar");
        JButton btnElim = new JButton("Eliminar");

        btnAlta.addActionListener(e -> {
            Vehiculo v = new Vehiculo(0, Integer.parseInt(txtIdCliente.getText()),
                    Integer.parseInt(txtIdModelo.getText()), Integer.parseInt(txtAnio.getText()),
                    txtPlaca.getText(), txtVin.getText());
            if (dao.agregar(v)) {
                JOptionPane.showMessageDialog(this, "Vehículo guardado");
                cargar.run();
            } else {
                JOptionPane.showMessageDialog(this, "Error al guardar vehículo");
            }
        });

        btnMod.addActionListener(e -> {
            if (txtId.getText().isEmpty()) return;
            Vehiculo v = new Vehiculo(Integer.parseInt(txtId.getText()), Integer.parseInt(txtIdCliente.getText()),
                    Integer.parseInt(txtIdModelo.getText()), Integer.parseInt(txtAnio.getText()),
                    txtPlaca.getText(), txtVin.getText());
            if (dao.modificar(v)) {
                JOptionPane.showMessageDialog(this, "Vehículo actualizado");
                cargar.run();
            }
        });

        btnElim.addActionListener(e -> {
            if (txtId.getText().isEmpty()) return;
            if (dao.eliminar(Integer.parseInt(txtId.getText()))) {
                JOptionPane.showMessageDialog(this, "Vehículo dado de baja");
                cargar.run();
            }
        });

        tabla.getSelectionModel().addListSelectionListener(e -> {
            int f = tabla.getSelectedRow();
            if (f != -1) {
                txtId.setText(modelo.getValueAt(f, 0).toString());
                txtIdCliente.setText(modelo.getValueAt(f, 1).toString());
                txtIdModelo.setText(modelo.getValueAt(f, 2).toString());
                txtAnio.setText(modelo.getValueAt(f, 3).toString());
                txtPlaca.setText(modelo.getValueAt(f, 4).toString());
                txtVin.setText(modelo.getValueAt(f, 5).toString());
            }
        });

        JPanel botones = new JPanel();
        botones.add(btnAlta); botones.add(btnMod); botones.add(btnElim);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(form, BorderLayout.CENTER);
        norte.add(botones, BorderLayout.SOUTH);

        panel.add(norte, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        cargar.run();
        return panel;
    }

    // ---------------- MÓDULO 3: PÓLIZAS ----------------
    private JPanel crearPanelPolizas() {
        PolizaDAO dao = new PolizaDAO();
        JPanel panel = new JPanel(new BorderLayout(8, 8));

        JTextField txtId = new JTextField(5); txtId.setEditable(false);
        JTextField txtNumPoliza = new JTextField(10);
        JTextField txtIdCliente = new JTextField(5);
        JTextField txtIdVehiculo = new JTextField(5);
        JTextField txtIdAseg = new JTextField(5);
        JTextField txtIdCob = new JTextField(5);
        JTextField txtInicio = new JTextField("2026-12-01", 10);
        JTextField txtFin = new JTextField("2027-12-01", 10);
        JTextField txtPrima = new JTextField(8);
        JTextField txtEstado = new JTextField("Activa", 8);

        JPanel form = new JPanel(new GridLayout(5, 4, 5, 5));
        form.add(new JLabel("ID:")); form.add(txtId);
        form.add(new JLabel("Núm. Póliza:")); form.add(txtNumPoliza);
        form.add(new JLabel("ID Cliente:")); form.add(txtIdCliente);
        form.add(new JLabel("ID Vehículo:")); form.add(txtIdVehiculo);
        form.add(new JLabel("ID Aseguradora:")); form.add(txtIdAseg);
        form.add(new JLabel("ID Cobertura:")); form.add(txtIdCob);
        form.add(new JLabel("Inicio (AAAA-MM-DD):")); form.add(txtInicio);
        form.add(new JLabel("Vencimiento (AAAA-MM-DD):")); form.add(txtFin);
        form.add(new JLabel("Precio:")); form.add(txtPrima);
        form.add(new JLabel("Estado:")); form.add(txtEstado);

        DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID", "Póliza", "Cliente", "Vehículo", "Aseg.", "Cob.", "Inicio", "Vence", "Precio", "Estado"}, 0
        );
        JTable tabla = new JTable(modelo);

        Runnable cargar = () -> {
            modelo.setRowCount(0);
            for (Poliza p : dao.listar()) {
                modelo.addRow(new Object[]{
                    p.getIdPoliza(), p.getNumeroPoliza(), p.getIdCliente(), p.getIdVehiculo(),
                    p.getIdAseguradora(), p.getIdCobertura(), p.getFechaInicio(), p.getFechaVencimiento(),
                    p.getPrimaTotal(), p.getEstado()
                });
            }
        };

        JButton btnAlta = new JButton("Alta");
        JButton btnMod = new JButton("Modificar");
        JButton btnElim = new JButton("Eliminar");

        btnAlta.addActionListener(e -> {
            Poliza p = new Poliza(0, txtNumPoliza.getText(),
                    Integer.parseInt(txtIdCliente.getText()), Integer.parseInt(txtIdVehiculo.getText()),
                    Integer.parseInt(txtIdAseg.getText()), Integer.parseInt(txtIdCob.getText()),
                    Date.valueOf(txtInicio.getText()), Date.valueOf(txtFin.getText()),
                    new BigDecimal(txtPrima.getText()), txtEstado.getText());
            if (dao.agregar(p)) {
                JOptionPane.showMessageDialog(this, "Póliza guardada");
                cargar.run();
            } else {
                JOptionPane.showMessageDialog(this, "Error al guardar póliza (revisa fechas y datos)");
            }
        });

        btnMod.addActionListener(e -> {
            if (txtId.getText().isEmpty()) return;
            Poliza p = new Poliza(Integer.parseInt(txtId.getText()), txtNumPoliza.getText(),
                    Integer.parseInt(txtIdCliente.getText()), Integer.parseInt(txtIdVehiculo.getText()),
                    Integer.parseInt(txtIdAseg.getText()), Integer.parseInt(txtIdCob.getText()),
                    Date.valueOf(txtInicio.getText()), Date.valueOf(txtFin.getText()),
                    new BigDecimal(txtPrima.getText()), txtEstado.getText());
            if (dao.modificar(p)) {
                JOptionPane.showMessageDialog(this, "Póliza actualizada");
                cargar.run();
            }
        });

        btnElim.addActionListener(e -> {
            if (txtId.getText().isEmpty()) return;
            if (dao.eliminar(Integer.parseInt(txtId.getText()))) {
                JOptionPane.showMessageDialog(this, "Póliza cancelada");
                cargar.run();
            }
        });

        tabla.getSelectionModel().addListSelectionListener(e -> {
            int f = tabla.getSelectedRow();
            if (f != -1) {
                txtId.setText(modelo.getValueAt(f, 0).toString());
                txtNumPoliza.setText(modelo.getValueAt(f, 1).toString());
                txtIdCliente.setText(modelo.getValueAt(f, 2).toString());
                txtIdVehiculo.setText(modelo.getValueAt(f, 3).toString());
                txtIdAseg.setText(modelo.getValueAt(f, 4).toString());
                txtIdCob.setText(modelo.getValueAt(f, 5).toString());
                txtInicio.setText(modelo.getValueAt(f, 6).toString());
                txtFin.setText(modelo.getValueAt(f, 7).toString());
                txtPrima.setText(modelo.getValueAt(f, 8).toString());
                txtEstado.setText(modelo.getValueAt(f, 9).toString());
            }
        });

        JPanel botones = new JPanel();
        botones.add(btnAlta); botones.add(btnMod); botones.add(btnElim);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(form, BorderLayout.CENTER);
        norte.add(botones, BorderLayout.SOUTH);

        panel.add(norte, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        cargar.run();
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}