/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioInventario.controller;

/**
 *
 * @author USUARIO
 */
import bibliotecario.main.NavigationController;

import bibliotecarioInventario.model.Agregar;
import bibliotecarioInventario.model.GestionDao;
import bibliotecarioInventario.vista.TarjetaResultado;
import bibliotecarioInventario.vista.VistaGestion;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

public class ControllerGestion implements ActionListener {

    private VistaGestion vista;
    private GestionDao dao;

    public ControllerGestion(VistaGestion v) {
        this.vista = v;
        this.dao = new GestionDao();

        NavigationController nav = new NavigationController(vista);

        vista.panelIz.catalogo.setActionCommand("NAV_CATALOGO");
        vista.panelIz.reservas.setActionCommand("NAV_RESERVAS");
        vista.panelIz.devoluciones.setActionCommand("NAV_DEVOLUCIONES");
        vista.panelIz.actualizar.setActionCommand("NAV_ACTUALIZAR");
        vista.panelIz.actualizarEjemplar.setActionCommand("NAV_INVENTARIO");
        vista.panelIz.agregarEjemplar.setActionCommand("NAV_GESTION");

        vista.panelIz.catalogo.addActionListener(nav);
        vista.panelIz.reservas.addActionListener(nav);
        vista.panelIz.devoluciones.addActionListener(nav);
        vista.panelIz.actualizar.addActionListener(nav);
        vista.panelIz.actualizarEjemplar.addActionListener(nav);
        vista.panelIz.agregarEjemplar.addActionListener(nav);

        vista.btnBuscar.addActionListener(this);
        vista.btnVolver.addActionListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.btnBuscar) {

            String criterio = vista.txtBuscar.getText().trim();

            if (criterio.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingrese un título o ISBN");
                return;
            }

            Agregar resultado = dao.buscarMaterial(criterio);

            if (resultado != null) {

                TarjetaResultado tr = vista.agregarTarjeta(
                        resultado.getTitulo(),
                        resultado.getAutor(),
                        resultado.getEditorial(),
                        resultado.getAñoPublicacion(),
                        resultado.getIsbn(),
                        resultado.getCodigoDewey(),
                        resultado.getImagenUrl()
                );

                tr.btnSeleccionarImagen.addActionListener(ev -> {

                    if (!tr.txtTitulo.isEditable()) {
                        return;
                    }
                    JFileChooser selector = new JFileChooser();

                    FileNameExtensionFilter filtro
                            = new FileNameExtensionFilter("Imagenes", "jpg", "png", "jpeg");

                    selector.setFileFilter(filtro);

                    int estado = selector.showOpenDialog(null);

                    if (estado == JFileChooser.APPROVE_OPTION) {

                        File archivo = selector.getSelectedFile();

                        String rutaFinal = copiarImagen(archivo);

                        if (rutaFinal != null) {
                            tr.txtImagenUrl.setText(rutaFinal);
                            tr.actualizarVistaPrevia(rutaFinal);
                        } else {
                            JOptionPane.showMessageDialog(null, "Error al guardar imagen");
                        }
                    }
                });

                for (ActionListener al : tr.btnActualizar.getActionListeners()) {
                    tr.btnActualizar.removeActionListener(al);
                }

                tr.btnActualizar.addActionListener(ev -> {

                    if (!tr.txtTitulo.isEditable()) {

                        habilitarEdicion(tr, true);
                        tr.btnActualizar.setText("Guardar");

                    } else {

                        Agregar datos = new Agregar();

                        datos.setTitulo(tr.txtTitulo.getText().trim());
                        datos.setAutor(tr.txtAutor.getText().trim());
                        datos.setEditorial(tr.txtEditorial.getText().trim());
                        datos.setIsbn(tr.txtIsbn.getText().trim());
                        datos.setImagenUrl(tr.txtImagenUrl.getText().trim());

                        String anio = tr.txtAnio.getText().trim();
                        datos.setAñoPublicacion(anio.length() >= 4 ? anio.substring(0, 4) : anio);

                        int r = dao.actualizarMaterial(datos);

                        if (r > 0) {
                            JOptionPane.showMessageDialog(null, "Actualizado correctamente");

                            habilitarEdicion(tr, false);
                            tr.btnActualizar.setText("Actualizar");

                        } else {
                            JOptionPane.showMessageDialog(null, "Error al actualizar");
                        }
                    }
                });

                for (ActionListener al : tr.btnEliminar.getActionListeners()) {
                    tr.btnEliminar.removeActionListener(al);
                }

                tr.btnEliminar.addActionListener(ev -> {

                    int op = JOptionPane.showConfirmDialog(
                            null,
                            "¿Eliminar este material?",
                            "Confirmación",
                            JOptionPane.YES_NO_OPTION
                    );

                    if (op == JOptionPane.YES_OPTION) {

                        int r = dao.eliminarMaterial(tr.txtIsbn.getText());

                        if (r > 0) {
                            JOptionPane.showMessageDialog(null, "Eliminado");
                            vista.removerTarjeta(tr);
                        } else {
                            JOptionPane.showMessageDialog(null, "Error al eliminar");
                        }
                    }
                });

            } else {
                JOptionPane.showMessageDialog(null, "No existe ese material");
            }
        }
    }

    public String copiarImagen(File archivoOrigen) {

        try {
            String carpetaDestino = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\ImagenesDePortadas\\";

            File directorio = new File(carpetaDestino);
            if (!directorio.exists()) {
                directorio.mkdirs();
            }

            String nombreArchivo = System.currentTimeMillis() + "_" + archivoOrigen.getName();

            File archivoDestino = new File(carpetaDestino + nombreArchivo);

            java.nio.file.Files.copy(
                    archivoOrigen.toPath(),
                    archivoDestino.toPath(),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
            );

            return archivoDestino.getAbsolutePath();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void habilitarEdicion(TarjetaResultado tr, boolean estado) {

        tr.txtTitulo.setEditable(estado);
        tr.txtAutor.setEditable(estado);
        tr.txtEditorial.setEditable(estado);
        tr.txtAnio.setEditable(estado);

        tr.btnSeleccionarImagen.setEnabled(estado);
    }
}
