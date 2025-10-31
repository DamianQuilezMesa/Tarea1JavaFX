module Tarea1JavaFX {
	requires javafx.controls;
	requires javafx.fxml;
	requires java.desktop;
	requires javafx.base;
	
	opens application to javafx.graphics, javafx.fxml;
	opens modelo to javafx.base;

	    
	    exports application;
	
}
