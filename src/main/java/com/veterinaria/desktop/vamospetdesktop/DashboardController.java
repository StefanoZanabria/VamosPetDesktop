package com.veterinaria.desktop.vamospetdesktop;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.kordamp.bootstrapfx.BootstrapFX;
import java.io.IOException;
import java.util.List;

public class DashboardController {

    @FXML private Label bienvenidaLabel, rolLabel, tituloDashboard;
    @FXML private Button btnCerrarSesion, btnGuardarEspecialidad, btnGuardarProducto;
    @FXML private VBox menuCliente, menuAdmin, menuSupremo, boxCancelacion, boxAccionesCarrito;

    @FXML private VBox panelCliente, panelReserva, panelMisCitas, panelTienda, panelCarrito, panelMascotas, panelCrearAdmin, panelBorrarAdmin, panelCrearEspecialidad, panelCrearProducto, panelClientesAdmin, panelEnConstruccion;

    @FXML private ComboBox<Mascota> comboMascotaReserva;
    @FXML private ComboBox<Especialista> comboEspecialista;
    @FXML private ComboBox<String> comboHorario;
    @FXML private ComboBox<Integer> comboCitasCliente;
    @FXML private Label lblMensajeReserva, lblProximaCita, lblMensajeCancelacion, lblListaMisCitas;

    @FXML private ComboBox<Producto> comboProductosTienda;
    @FXML private ComboBox<Producto> comboQuitarProducto;
    @FXML private Label lblListaProductos, lblDetalleCarrito, lblTotalCarrito, lblMensajeTienda, lblMensajeCarrito;

    @FXML private TextField txtNombreMascota, txtEspecieMascota;
    @FXML private Label lblMensajeMascota, lblListaMascotas;

    @FXML private ComboBox<String> comboClientesParaAdmin;
    @FXML private Label lblMensajeAdmin;
    @FXML private ComboBox<String> comboAdminsBorrar;
    @FXML private Label lblMensajeBorrarAdmin;

    @FXML private TextField txtNombreEspecialidad, txtDescripcionEspecialidad;
    @FXML private ComboBox<String> comboDiaHorario, comboHoraHorario, comboAmPmHorario;
    @FXML private Label lblMensajeEspecialidad;

    @FXML private TextField txtNombreProd, txtCategoriaProd, txtPrecioProd, txtStockProd, txtTipoProd, txtMarcaProd;
    @FXML private CheckBox chkRecetaProd;
    @FXML private Label lblMensajeProducto;

    @FXML private ComboBox<String> comboClientesGestion;
    @FXML private Label lblMensajeClientesAdmin;

    private Usuario usuarioActual;

    public void setUsuarioLogueado(Usuario usuario) {
        this.usuarioActual = usuario;
        bienvenidaLabel.setText("¡Hola, " + usuario.getCorreo() + "! Bienvenido a tu panel.");

        menuCliente.setVisible(false); menuCliente.setManaged(false);
        menuAdmin.setVisible(false); menuAdmin.setManaged(false);
        menuSupremo.setVisible(false); menuSupremo.setManaged(false);
        ocultarTodosLosPaneles();

        if (usuario.getRol() == 3) {
            rolLabel.setText("👑 Administrador Supremo");
            menuAdmin.setVisible(true); menuAdmin.setManaged(true);
            menuSupremo.setVisible(true); menuSupremo.setManaged(true);
            onInicioClick();
        } else if (usuario.getRol() == 2) {
            rolLabel.setText("🛡️ Panel de Administración");
            menuAdmin.setVisible(true); menuAdmin.setManaged(true);
            onInicioClick();
        } else {
            rolLabel.setText("👤 Perfil de Cliente");
            menuCliente.setVisible(true); menuCliente.setManaged(true);
            cargarDatosReserva();
            onInicioClick();
        }

        if(btnGuardarEspecialidad != null) {
            btnGuardarEspecialidad.disableProperty().bind(
                    txtNombreEspecialidad.textProperty().isEmpty()
                            .or(txtDescripcionEspecialidad.textProperty().isEmpty())
                            .or(comboDiaHorario.valueProperty().isNull())
                            .or(comboHoraHorario.valueProperty().isNull())
                            .or(comboAmPmHorario.valueProperty().isNull())
            );
        }

        if(btnGuardarProducto != null) {
            btnGuardarProducto.disableProperty().bind(
                    txtNombreProd.textProperty().isEmpty()
                            .or(txtPrecioProd.textProperty().isEmpty())
                            .or(txtStockProd.textProperty().isEmpty())
            );
        }
    }

    private void ocultarTodosLosPaneles() {
        panelCliente.setVisible(false); panelCliente.setManaged(false);
        panelReserva.setVisible(false); panelReserva.setManaged(false);
        panelMisCitas.setVisible(false); panelMisCitas.setManaged(false);
        panelTienda.setVisible(false); panelTienda.setManaged(false);
        panelCarrito.setVisible(false); panelCarrito.setManaged(false);
        panelMascotas.setVisible(false); panelMascotas.setManaged(false);
        panelCrearAdmin.setVisible(false); panelCrearAdmin.setManaged(false);
        panelBorrarAdmin.setVisible(false); panelBorrarAdmin.setManaged(false);
        panelCrearEspecialidad.setVisible(false); panelCrearEspecialidad.setManaged(false);
        panelCrearProducto.setVisible(false); panelCrearProducto.setManaged(false);
        panelClientesAdmin.setVisible(false); panelClientesAdmin.setManaged(false);
        panelEnConstruccion.setVisible(false); panelEnConstruccion.setManaged(false);

        if(lblMensajeMascota != null) lblMensajeMascota.setText("");
        if(lblMensajeAdmin != null) lblMensajeAdmin.setText("");
        if(lblMensajeBorrarAdmin != null) lblMensajeBorrarAdmin.setText("");
        if(lblMensajeEspecialidad != null) lblMensajeEspecialidad.setText("");
        if(lblMensajeProducto != null) lblMensajeProducto.setText("");
        if(lblMensajeClientesAdmin != null) lblMensajeClientesAdmin.setText("");
        if(lblMensajeReserva != null) lblMensajeReserva.setText("");
        if(lblMensajeCancelacion != null) lblMensajeCancelacion.setText("");
        if(lblMensajeTienda != null) lblMensajeTienda.setText("");
        if(lblMensajeCarrito != null) lblMensajeCarrito.setText("");
    }

    @FXML protected void onInicioClick() {
        ocultarTodosLosPaneles();
        panelCliente.setVisible(true); panelCliente.setManaged(true);
        tituloDashboard.setText("Mi Portal Vamos Pet");
    }

    @FXML protected void onTiendaClick() {
        ocultarTodosLosPaneles();
        panelTienda.setVisible(true);
        panelTienda.setManaged(true);
        tituloDashboard.setText("Tienda Virtual");
        cargarCatalogoTienda();
    }

    private void cargarCatalogoTienda() {
        List<Producto> productos = TiendaDAO.obtenerProductos();
        if (productos.isEmpty()) {
            lblListaProductos.setText("No hay productos disponibles en este momento.");
            comboProductosTienda.setItems(FXCollections.observableArrayList());
        } else {
            StringBuilder sb = new StringBuilder();
            for (Producto p : productos) {
                sb.append("📦 ").append(p.getNombre()).append(" | 🏷️ ").append(p.getCategoria())
                        .append(" | 💰 S/ ").append(String.format("%.2f", p.getPrecio()))
                        .append(" | Stock: ").append(p.getStock()).append("\n");
            }
            lblListaProductos.setText(sb.toString());
            comboProductosTienda.setItems(FXCollections.observableArrayList(productos));
        }
    }

    @FXML protected void onAgregarAlCarritoClick() {
        Producto seleccionado = comboProductosTienda.getValue();
        if (seleccionado == null) {
            lblMensajeTienda.setText("⚠️ Seleccione un producto para agregar.");
            lblMensajeTienda.setStyle("-fx-text-fill: #F87171;");
            return;
        }
        TiendaDAO.agregarAlCarrito(seleccionado);
        lblMensajeTienda.setText("✅ ¡" + seleccionado.getNombre() + " agregado al carrito!");
        lblMensajeTienda.setStyle("-fx-text-fill: #34D399;");
    }

    @FXML protected void onCarritoClick() {
        ocultarTodosLosPaneles();
        panelCarrito.setVisible(true);
        panelCarrito.setManaged(true);
        tituloDashboard.setText("Carrito de Compras");
        actualizarVistaCarrito();
    }

    private void actualizarVistaCarrito() {
        List<Producto> carrito = TiendaDAO.getCarrito();
        if (carrito.isEmpty()) {
            lblDetalleCarrito.setText("Tu carrito de compras está vacío.");
            boxAccionesCarrito.setVisible(false);
            boxAccionesCarrito.setManaged(false);
        } else {
            StringBuilder sb = new StringBuilder();
            for (Producto p : carrito) {
                sb.append("• ").append(p.getNombre()).append(" - S/ ").append(String.format("%.2f", p.getPrecio())).append("\n");
            }
            lblDetalleCarrito.setText(sb.toString());
            lblTotalCarrito.setText("Total a Pagar: S/ " + String.format("%.2f", TiendaDAO.calcularTotalCarrito()));
            comboQuitarProducto.setItems(FXCollections.observableArrayList(carrito));
            boxAccionesCarrito.setVisible(true);
            boxAccionesCarrito.setManaged(true);
        }
    }

    @FXML protected void onQuitarDelCarritoClick() {
        Producto p = comboQuitarProducto.getValue();
        if (p == null) {
            lblMensajeCarrito.setText("⚠️ Seleccione el producto que desea quitar.");
            lblMensajeCarrito.setStyle("-fx-text-fill: #F87171;");
            return;
        }
        TiendaDAO.removerDelCarrito(p);
        lblMensajeCarrito.setText("🗑️ Producto retirado del carrito.");
        lblMensajeCarrito.setStyle("-fx-text-fill: #34D399;");
        actualizarVistaCarrito();
    }

    @FXML protected void onComprarCarritoClick() {
        TiendaDAO.limpiarCarrito();
        lblMensajeCarrito.setText("🎉 ¡Compra realizada con éxito! Gracias por preferirnos.");
        lblMensajeCarrito.setStyle("-fx-text-fill: #34D399;");
        boxAccionesCarrito.setVisible(false);
        boxAccionesCarrito.setManaged(false);
        lblDetalleCarrito.setText("Tu carrito de compras está vacío.");
    }

    @FXML protected void onMisCitasClick() {
        ocultarTodosLosPaneles();
        panelMisCitas.setVisible(true);
        panelMisCitas.setManaged(true);
        tituloDashboard.setText("Mis Citas");
        actualizarListaMisCitas();
    }

    private void actualizarListaMisCitas() {
        List<Cita> listaCitas = ReservaDAO.obtenerCitasCliente(usuarioActual.getCorreo());
        if (!listaCitas.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            List<Integer> idsCitas = new java.util.ArrayList<>();
            for (Cita c : listaCitas) {
                sb.append(c.toString()).append("\n");
                idsCitas.add(c.getId());
            }
            lblListaMisCitas.setText(sb.toString());
            comboCitasCliente.setItems(FXCollections.observableArrayList(idsCitas));
            boxCancelacion.setVisible(true);
            boxCancelacion.setManaged(true);
        } else {
            lblListaMisCitas.setText("No tienes citas pendientes registradas.");
            boxCancelacion.setVisible(false);
            boxCancelacion.setManaged(false);
        }
    }

    @FXML protected void onCancelarCitaClick() {
        Integer citaId = comboCitasCliente.getValue();
        if (citaId == null) {
            lblMensajeCancelacion.setText("⚠️ Seleccione el ID de la cita.");
            lblMensajeCancelacion.setStyle("-fx-text-fill: #F87171;");
            return;
        }
        if (ReservaDAO.cancelarCitaPorId(citaId, usuarioActual.getCorreo())) {
            lblMensajeCancelacion.setText("✅ Cita #" + citaId + " cancelada con éxito.");
            lblMensajeCancelacion.setStyle("-fx-text-fill: #34D399;");
            actualizarListaMisCitas();
        } else {
            lblMensajeCancelacion.setText("❌ No se puede cancelar (debe ser con más de 24h de anticipación).");
            lblMensajeCancelacion.setStyle("-fx-text-fill: #F87171;");
        }
    }

    @FXML protected void onEnConstruccionClick() {
        ocultarTodosLosPaneles();
        panelEnConstruccion.setVisible(true);
        panelEnConstruccion.setManaged(true);
        tituloDashboard.setText("Módulo en Desarrollo");
    }

    @FXML protected void onGestionClientesClick() {
        ocultarTodosLosPaneles();
        panelClientesAdmin.setVisible(true);
        panelClientesAdmin.setManaged(true);
        tituloDashboard.setText("Gestión de Clientes");
        comboClientesGestion.setItems(FXCollections.observableArrayList(UsuarioDAO.obtenerListaClientes()));
    }

    @FXML protected void onBorrarClienteInfraccionClick() {
        String correo = comboClientesGestion.getValue();
        if (correo == null || correo.isEmpty()) {
            lblMensajeClientesAdmin.setText("⚠️ Seleccione un cliente.");
            lblMensajeClientesAdmin.setStyle("-fx-text-fill: #F87171;");
            return;
        }
        if (UsuarioDAO.eliminarUsuarioPorCorreo(correo)) {
            lblMensajeClientesAdmin.setText("✅ Cliente dado de baja.");
            lblMensajeClientesAdmin.setStyle("-fx-text-fill: #34D399;");
            onGestionClientesClick();
        } else {
            lblMensajeClientesAdmin.setText("❌ Error al dar de baja.");
            lblMensajeClientesAdmin.setStyle("-fx-text-fill: #F87171;");
        }
    }

    @FXML protected void onMisEngreidosClick() {
        ocultarTodosLosPaneles();
        panelMascotas.setVisible(true);
        panelMascotas.setManaged(true);
        tituloDashboard.setText("Mis Engreídos");
        actualizarListaMascotas();
    }

    @FXML protected void onRegistrarMascotaClick() {
        String nombre = txtNombreMascota.getText();
        String especie = txtEspecieMascota.getText();
        if(nombre.isEmpty() || especie.isEmpty()) {
            lblMensajeMascota.setText("⚠️ Llena todos los campos.");
            lblMensajeMascota.setStyle("-fx-text-fill: #F87171;");
            return;
        }
        String idGen = MascotaDAO.registrarMascota(nombre, especie, usuarioActual.getCorreo());
        if (idGen != null) {
            lblMensajeMascota.setText("✅ Mascota registrada con ID: " + idGen);
            lblMensajeMascota.setStyle("-fx-text-fill: #34D399;");
            txtNombreMascota.clear(); txtEspecieMascota.clear();
            actualizarListaMascotas();
        } else {
            lblMensajeMascota.setText("❌ Error en Base de Datos.");
            lblMensajeMascota.setStyle("-fx-text-fill: #F87171;");
        }
    }

    private void actualizarListaMascotas() {
        List<Mascota> misMascotas = MascotaDAO.obtenerMascotasDeCliente(usuarioActual.getCorreo());
        if(misMascotas.isEmpty()) {
            lblListaMascotas.setText("Aún no tienes mascotas.");
        } else {
            StringBuilder sb = new StringBuilder();
            for(Mascota m : misMascotas) {
                sb.append(m.getIdUnico()).append(" - ").append(m.getNombre()).append(" (").append(m.getEspecie()).append(")\n");
            }
            lblListaMascotas.setText(sb.toString());
        }
    }

    @FXML protected void onCrearAdminClick() {
        ocultarTodosLosPaneles();
        panelCrearAdmin.setVisible(true);
        panelCrearAdmin.setManaged(true);
        tituloDashboard.setText("Gestión de Accesos");
        comboClientesParaAdmin.setItems(FXCollections.observableArrayList(UsuarioDAO.obtenerListaClientes()));
    }

    @FXML protected void onGuardarNuevoAdminClick() {
        String correo = comboClientesParaAdmin.getValue();
        if(correo == null || correo.isEmpty()) {
            lblMensajeAdmin.setText("⚠️ Seleccione un cliente.");
            lblMensajeAdmin.setStyle("-fx-text-fill: #F87171;");
            return;
        }
        if (UsuarioDAO.ascenderAAdmin(correo)) {
            lblMensajeAdmin.setText("✅ Ascendido a Administrador.");
            lblMensajeAdmin.setStyle("-fx-text-fill: #34D399;");
            onCrearAdminClick();
        } else {
            lblMensajeAdmin.setText("❌ Error al ascender.");
            lblMensajeAdmin.setStyle("-fx-text-fill: #F87171;");
        }
    }

    @FXML protected void onBorrarAdminClick() {
        ocultarTodosLosPaneles();
        panelBorrarAdmin.setVisible(true);
        panelBorrarAdmin.setManaged(true);
        tituloDashboard.setText("Eliminar Administrador");
        comboAdminsBorrar.setItems(FXCollections.observableArrayList(UsuarioDAO.obtenerListaAdmins()));
    }

    @FXML protected void onEjecutarBorrarAdminClick() {
        String correo = comboAdminsBorrar.getValue();
        if(correo == null || correo.isEmpty()) {
            lblMensajeBorrarAdmin.setText("⚠️ Seleccione un administrador.");
            lblMensajeBorrarAdmin.setStyle("-fx-text-fill: #F87171;");
            return;
        }
        if (UsuarioDAO.eliminarAdministrador(correo)) {
            lblMensajeBorrarAdmin.setText("✅ Administrador degradado.");
            lblMensajeBorrarAdmin.setStyle("-fx-text-fill: #34D399;");
            onBorrarAdminClick();
        } else {
            lblMensajeBorrarAdmin.setText("❌ No se pudo eliminar.");
            lblMensajeBorrarAdmin.setStyle("-fx-text-fill: #F87171;");
        }
    }

    @FXML protected void onAbrirCrearEspecialidadClick() {
        ocultarTodosLosPaneles();
        panelCrearEspecialidad.setVisible(true);
        panelCrearEspecialidad.setManaged(true);
        tituloDashboard.setText("Registrar Especialidad y Horario");

        comboDiaHorario.setItems(FXCollections.observableArrayList("Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"));
        comboHoraHorario.setItems(FXCollections.observableArrayList("08:00", "09:00", "10:00", "11:00", "12:00", "01:00", "02:00", "03:00", "04:00", "05:00", "06:00", "07:00", "08:00"));
        comboAmPmHorario.setItems(FXCollections.observableArrayList("AM", "PM"));
    }

    @FXML protected void onGuardarEspecialidadConHorarioClick() {
        String nombreDoc = txtNombreEspecialidad.getText();
        String especialidad = txtDescripcionEspecialidad.getText();
        String dia = comboDiaHorario.getValue();
        String hora = comboHoraHorario.getValue();
        String amPm = comboAmPmHorario.getValue();

        if (ReservaDAO.registrarEspecialidadConHorario(nombreDoc, especialidad, dia, hora, amPm)) {
            lblMensajeEspecialidad.setText("✅ Especialidad y Horario registrados con éxito.");
            lblMensajeEspecialidad.setStyle("-fx-text-fill: #34D399;");
            txtNombreEspecialidad.clear(); txtDescripcionEspecialidad.clear();
            comboDiaHorario.setValue(null); comboHoraHorario.setValue(null); comboAmPmHorario.setValue(null);
        } else {
            lblMensajeEspecialidad.setText("❌ Error: Este doctor ya tiene asignado este horario exacto.");
            lblMensajeEspecialidad.setStyle("-fx-text-fill: #F87171;");
        }
    }

    @FXML protected void onAbrirCrearProductoClick() {
        ocultarTodosLosPaneles();
        panelCrearProducto.setVisible(true);
        panelCrearProducto.setManaged(true);
        tituloDashboard.setText("Registrar Nuevo Producto");
    }

    @FXML protected void onGuardarProductoClick() {
        try {
            String nombre = txtNombreProd.getText();
            String cat = txtCategoriaProd.getText();
            double precio = Double.parseDouble(txtPrecioProd.getText());
            int stock = Integer.parseInt(txtStockProd.getText());
            boolean receta = chkRecetaProd.isSelected();
            String tipo = txtTipoProd.getText();
            String marca = txtMarcaProd.getText();

            if (TiendaDAO.registrarProducto(nombre, cat, precio, stock, receta, tipo, marca)) {
                lblMensajeProducto.setText("✅ Producto registrado en la tienda.");
                lblMensajeProducto.setStyle("-fx-text-fill: #34D399;");
                txtNombreProd.clear(); txtCategoriaProd.clear(); txtPrecioProd.clear();
                txtStockProd.clear(); txtTipoProd.clear(); txtMarcaProd.clear(); chkRecetaProd.setSelected(false);
            } else {
                lblMensajeProducto.setText("❌ Error al registrar producto.");
                lblMensajeProducto.setStyle("-fx-text-fill: #F87171;");
            }
        } catch (NumberFormatException e) {
            lblMensajeProducto.setText("⚠️ Ingrese valores numéricos válidos en precio y stock.");
            lblMensajeProducto.setStyle("-fx-text-fill: #F87171;");
        }
    }

    @FXML protected void onAbrirReservaClick() {
        List<Mascota> misMascotas = MascotaDAO.obtenerMascotasDeCliente(usuarioActual.getCorreo());
        if (misMascotas.isEmpty()) {
            ocultarTodosLosPaneles();
            panelCliente.setVisible(true); panelCliente.setManaged(true);
            tituloDashboard.setText("Mi Portal Vamos Pet");
            if(lblProximaCita != null) {
                lblProximaCita.setText("⚠️ ¡Atención! Debes registrar al menos una mascota antes de reservar.");
            }
            return;
        }
        ocultarTodosLosPaneles();
        panelReserva.setVisible(true); panelReserva.setManaged(true);
        tituloDashboard.setText("Reserva de Citas");

        // Cargamos las mascotas con sus nombres limpios en el ComboBox
        comboMascotaReserva.setItems(FXCollections.observableArrayList(misMascotas));
        comboEspecialista.setItems(FXCollections.observableArrayList(ReservaDAO.getEspecialistas()));
        comboHorario.setItems(FXCollections.observableArrayList(ReservaDAO.getHorariosDisponibles()));
    }

    private void cargarDatosReserva() {
        comboEspecialista.setItems(FXCollections.observableArrayList(ReservaDAO.getEspecialistas()));
        comboHorario.setItems(FXCollections.observableArrayList(ReservaDAO.getHorariosDisponibles()));
    }

    @FXML protected void onConfirmarReservaClick() {
        Mascota mascotaSeleccionada = comboMascotaReserva.getValue();
        Especialista doc = comboEspecialista.getValue();
        String horario = comboHorario.getValue();

        if (mascotaSeleccionada == null || doc == null || horario == null) {
            lblMensajeReserva.setText("⚠️ Selecciona una mascota, un doctor y un horario.");
            lblMensajeReserva.setStyle("-fx-text-fill: #F87171;"); return;
        }

        ReservaDAO.guardarCitaParaMascota(usuarioActual.getCorreo(), mascotaSeleccionada.getIdUnico(), doc.getId(), horario);
        lblMensajeReserva.setText("✅ ¡CITA RESERVADA PARA " + mascotaSeleccionada.getNombre().toUpperCase() + "!");
        lblMensajeReserva.setStyle("-fx-text-fill: #34D399;");
        onMisCitasClick();
    }

    @FXML protected void onCerrarSesionClick() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene loginScene = new Scene(fxmlLoader.load(), 800, 600);
        loginScene.getStylesheets().add(BootstrapFX.bootstrapFXStylesheet());
        Stage ventanaActual = (Stage) btnCerrarSesion.getScene().getWindow();
        ventanaActual.setScene(loginScene);
    }
}