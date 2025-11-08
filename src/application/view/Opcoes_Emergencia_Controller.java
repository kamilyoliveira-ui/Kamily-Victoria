package application.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class Opcoes_Emergencia_Controller {
	@FXML
    private Button btnBombeiros;

    @FXML
    private Button btnLigue180;

    @FXML
    private Button btnPolicia;

    @FXML
    private Button btnSamu;
    
    @FXML
    private Button btnSair;
    
    @FXML
    private void initialize() {
    	
        // Quando clicar em qualquer botão, chama o alerta
        btnSamu.setOnAction(e -> mostrarAlerta("Samu 192"));
        btnBombeiros.setOnAction(e -> mostrarAlerta("Corpo de Bombeiros"));
        btnPolicia.setOnAction(e -> mostrarAlerta("Polícia Militar"));
        btnLigue180.setOnAction(e -> mostrarAlerta("Central de Atendimento à Mulher 180"));
    }

    private void mostrarAlerta(String servico) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Chamada de Emergência");
        alert.setHeaderText(null);
        alert.setContentText("Chamada encaminhada para " + servico + ".");
        alert.showAndWait();
    }
    
    @FXML
    protected void Sair() {
    		try {
    			/*PEGA A CENA DA JANELA ATUAL*/
    			Stage stage = (Stage) btnSair.getScene().getWindow();
    			/*LOCALIZA O FORM*/
    			AnchorPane form = (AnchorPane) stage.getScene().lookup("#form");
    			
    			/*CARREGA INICIO SISTEMA*/
    			Parent fxml=FXMLLoader.load(getClass().getResource("Plano_Fundo.fxml"));
    			form.getChildren().setAll(fxml);
    			
    			form.setTopAnchor(fxml, 0.0);
    			form.setBottomAnchor(fxml, 0.0);
    			form.setLeftAnchor(fxml, 0.0);
    			form.setRightAnchor(fxml, 0.0);
    			
    			stage.setTitle("Sistema | Página Inicial");
   
    			
    		}catch (Exception e) {
    			e.printStackTrace();
    		}
    		
    }
    
    
}
