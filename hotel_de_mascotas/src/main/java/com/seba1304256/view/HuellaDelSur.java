package com.seba1304256.view;

import java.time.LocalDate;
import java.util.function.Function;

import com.seba1304256.controller.HotelController;
import com.seba1304256.model.Duenio;
import com.seba1304256.model.Estadia;
import com.seba1304256.model.EstadiaEspecial;
import com.seba1304256.model.EstadiaEstandar;
import com.seba1304256.model.EstadiaVip;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Spinner;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.HBox;


public class HuellaDelSur extends Application{
    private final HotelController controller = new HotelController();
    private final TableView<Estadia> tabla = new TableView<>();
    private final ComboBox<Duenio> cbDuenio = new ComboBox<>();
    private final TextField txf_rut = new TextField();
    private final TextField txf_nombre = new TextField();
    private final TextField txf_telefono = new TextField();
    private final TextField txf_correo = new TextField();
    private final TextField txf_mascota = new TextField();
    private final ComboBox<String> cbEspecie = new ComboBox<>(FXCollections.observableArrayList("Perro", "Gato"));
    private final Spinner<Integer> spNoches = new Spinner<> (1, 30, 1);
    private final DatePicker dpFecha = new DatePicker(LocalDate.now());
    private final ComboBox<String> cbTipo = new ComboBox<>(FXCollections.observableArrayList("Estandar","VIP", "Especial"));
    private final CheckBox chk_premium = new CheckBox("Alimentacion Premium");
    private final Spinner<Integer> spPaseos = new Spinner<>(0, 3, 0);
    private final ComboBox<String> cbHabitacion = new ComboBox<>(FXCollections.observableArrayList("Individual", "Suite"));
    private final Spinner<Integer> spAdmin = new Spinner<>(0, 4, 0);

    
    @Override
    public void start(Stage primaryStage) throws Exception {
       columna("codigo", Estadia::getCodigoEstadia);
       columna("Mascota", Estadia::getNombreMascota);
       columna("Especie", Estadia::getEspecie);
       columna("Duenio", e -> e.getDuenio().getNombreCompleto());
       columna("Noches", e -> String.valueOf(e.getNoches()));
       columna("Estado", Estadia::getEstado);
       columna("Costo", e -> "$" + (int) e.calcularCostoTotal() );
        
       tabla.setRowFactory(t -> new TableRow<>(){
        @Override
        public void updateSelected(boolean seleccionada) {
            super.updateSelected(seleccionada);
            setOpacity(seleccionada ? 0.6 : 1);
        }
        
        @Override
        protected void updateItem(Estadia e, boolean vacio){
            super.updateItem(e, vacio);
            if (vacio || e == null ) {
                setStyle("");
                return;
            }
             String color = switch (e.getEstado()) {
                    case "Registrada" -> "lightgray";
                    case "Confirmada" -> "lightblue";
                    case "En alojamiento" -> "orange";
                    default -> "lightgreen";
                };
                setStyle("-fx-background-color: " + color + "; -fx-text-background-color: black;");
            }
        });

        BorderPane raiz = new BorderPane(tabla);

        VBox formDuenio = new VBox(5, 
            new Label("RUT"), txf_rut, new Label("Nombre"), txf_nombre, 
            new Label("Telefono"), txf_telefono, new Label("Correo"), txf_correo, 
            boton("Registrar duenio", this::registrarDuenio));
        raiz.setRight(formDuenio);
        
        cbEspecie.setValue("Perro");
        cbTipo.setValue("Estandar");
        cbHabitacion.setValue("Individual");
        VBox formEstadia = new VBox(5,
                new Label("Duenio"), cbDuenio, new Label("Mascota"), txf_mascota,
                new Label("Especie"), cbEspecie, new Label("Noches"), spNoches,
                new Label("Fecha ingreso"), dpFecha, new Label("Tipo"), cbTipo,
                new Label("Paseos diarios (Estandar)"), spPaseos,
                new Label("Habitacion (VIP)"), cbHabitacion, chk_premium,
                new Label("Administraciones diarias (Especial)"), spAdmin,
                boton("Registrar estadia", this::registrar));
        raiz.setLeft(new ScrollPane(formEstadia));
         raiz.setBottom(new HBox(10, boton("Avanzar estado", this::avanzar), boton("Eliminar reserva", this::eliminar)));

        Label titulo = new Label("Huellas del Sur - Hotel de Mascotas");
        titulo.setMaxWidth(Double.MAX_VALUE);
        titulo.setStyle("-fx-background-color: #2f6f62; -fx-text-fill: white; -fx-font-size: 22px; -fx-padding: 14;");
        raiz.setTop(titulo);

        formDuenio.setPadding(new Insets(12));
        formEstadia.setPadding(new Insets(12));
        raiz.setStyle("-fx-background-color: #f4f1ea;");
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        
        primaryStage.setTitle("Huellas del sur");
        primaryStage.setScene(new Scene(raiz, 1100, 600));
        primaryStage.show();
        ejecutar(this::refrescar);
       }
       
       

       private void registrarDuenio() throws Exception {
        controller.registrarDuenio(new Duenio(txf_rut.getText().trim().toUpperCase(),
        txf_nombre.getText().trim(), txf_telefono.getText().trim(), txf_correo.getText().trim()));
        txf_rut.clear();
        txf_nombre.clear();
        txf_telefono.clear();
        txf_correo.clear();
        refrescar();
    
    }
        private void registrar() throws Exception {
        String mascota = txf_mascota.getText().trim();
        String especie = cbEspecie.getValue();
        int noches = spNoches.getValue();
        LocalDate fecha = dpFecha.getValue();
        Duenio duenio = cbDuenio.getValue();
        int paseos = spPaseos.getValue();
        int admin = spAdmin.getValue();

        
        Estadia e = switch (cbTipo.getValue()) {
            case "VIP" -> new EstadiaVip(null, mascota, especie, noches, fecha, "Registrada", duenio,
                    cbHabitacion.getValue(), chk_premium.isSelected());
            case "Especial" -> new EstadiaEspecial(null, mascota, especie, noches, fecha, "Registrada", duenio,
                    admin > 0, admin);
            default -> new EstadiaEstandar(null, mascota, especie, noches, fecha, "Registrada", duenio,
                    paseos > 0, paseos);
        };
        controller.registrar(e);
        txf_mascota.clear();
        refrescar();
    }

    private void avanzar() throws Exception {
        Estadia e = tabla.getSelectionModel().getSelectedItem();
        if (e == null)
            throw new IllegalStateException("Seleccione una estadia.");
        controller.avanzarEstado(e);
        refrescar();
    }
    
    private void eliminar() throws Exception {
        Estadia e = tabla.getSelectionModel().getSelectedItem();
        if (e == null)
            throw new IllegalStateException("Seleccione una estadia.");

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, "Eliminar " + e.getCodigoEstadia() + "?");
        if (alerta.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            controller.eliminar(e);
            refrescar();
        }
    }

        private void columna(String titulo, Function<Estadia, String> valor) {
        TableColumn<Estadia, String> c = new TableColumn<>(titulo);
        c.setCellValueFactory(d -> new SimpleStringProperty(valor.apply(d.getValue())));
        tabla.getColumns().add(c);
       }

        private void refrescar() throws Exception {
        cbDuenio.setItems(FXCollections.observableArrayList(controller.duenios()));
        tabla.setItems(FXCollections.observableArrayList(controller.estadias()));
    }

    private interface Accion {
        void run() throws Exception;
    }

    private Button boton(String texto, Accion accion) {
        Button b = new Button(texto);
        b.setOnAction(ev -> ejecutar(accion));
        b.setStyle("-fx-background-color: #2f6f62; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;");
        return b;
    }

    private void ejecutar(Accion accion) {
        try {
            accion.run();
        } catch (Exception ex) {
            new Alert(Alert.AlertType.ERROR, ex.getMessage()).showAndWait();
        }

}
}

