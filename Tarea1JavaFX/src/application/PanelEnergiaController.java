package application;

import java.util.ResourceBundle;

import java.net.URL;


import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.CheckBox;

public class PanelEnergiaController implements Initializable {
	
	
	@FXML
    private ComboBox<String> SelectorFuente;

	public void initialize(URL location, ResourceBundle resources) {
		SelectorFuente.getItems().addAll("Solar", "Eólica", "Red eléctrica");
		SelectorFuente.setValue("Selecciona la fuente de energía");
		
		
    }
	
	
}
