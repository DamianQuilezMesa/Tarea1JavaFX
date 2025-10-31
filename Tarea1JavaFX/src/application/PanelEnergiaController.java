package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import modelo.Consumo;
import modelo.Monitor;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;

public class PanelEnergiaController {

    @FXML
    private TableView tablaGeneral;

    @FXML
    private Button BtnMonitorizacion;

    @FXML
    private Button BtnStats;

    @FXML
    private void cargarMonitorizacion() {
        ObservableList<Monitor> datos = FXCollections.observableArrayList();

        try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\2damv19\\git\\Tarea1JavaFX\\Tarea1JavaFX\\src\\datos\\datos_monitor.csv"))) {
            String linea;
            br.readLine(); // Saltar cabecera
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length >= 2) {
                    datos.add(new Monitor(partes[0], Double.parseDouble(partes[1])));
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }

        TableColumn<Monitor, String> col1 = new TableColumn<>("Electrodoméstico");
        col1.setCellValueFactory(new PropertyValueFactory<>("electrodomestico"));

        TableColumn<Monitor, Double> col2 = new TableColumn<>("Consumo (kWh)");
        col2.setCellValueFactory(new PropertyValueFactory<>("consumo"));

        tablaGeneral.getColumns().setAll(col1, col2);
        tablaGeneral.setItems(datos);
    }

    @FXML
    private void cargarConsumo() {
        ObservableList<Consumo> datos = FXCollections.observableArrayList();

        try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\2damv19\\git\\Tarea1JavaFX\\Tarea1JavaFX\\src\\datos\\datos_consumo.csv"))) {
            String linea;
            br.readLine(); // Saltar cabecera
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length >= 2) {
                    LocalDate fecha = LocalDate.parse(partes[0]);
                    int kwh = Integer.parseInt(partes[1]);
                    datos.add(new Consumo(fecha, kwh));
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }

        TableColumn<Consumo, LocalDate> colFecha = new TableColumn<>("Fecha");
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));

        TableColumn<Consumo, Integer> colKwh = new TableColumn<>("kWh");
        colKwh.setCellValueFactory(new PropertyValueFactory<>("kwh"));

        tablaGeneral.getColumns().setAll(colFecha, colKwh);
        tablaGeneral.setItems(datos);
    }

}

	

