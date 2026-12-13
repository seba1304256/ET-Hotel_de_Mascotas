package com.seba1304256.view;

import java.util.function.Function;

import com.seba1304256.model.Duenio;
import com.seba1304256.model.Estadia;

import controller.HotelController;
import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HuellaDelSur extends Application{
    private final HotelController controller = new HotelController();
    private final TableView<Estadia> tabla = new TableView<>();
    private final ComboBox<Duenio> cbDuenio = new ComboBox<>();
    private final TextField txf_rut = new TextField();
    private final TextField txf_nombre = new TextField();
    private final TextField txf_telefono = new TextField();
    private final TextField txf_correo = new TextField();
    
    
    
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
        protected void updateItem(Estadia e, boolean vacio){
            super.updateItem(e, vacio);
            if (vacio || e == null ) {
                setStyle("");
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


        Stage stage = null;
        stage.setTitle("Huellas del sur");
        stage.setScene(new Scene(raiz, 1100, 600));
        stage.show();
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


        private void columna(String titulo, Function<Estadia, String> valor) {
        TableColumn<Estadia, String> c = new TableColumn<>(titulo);
        c.setCellValueFactory(d -> new SimpleStringProperty(valor.apply(d.getValue())));
      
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