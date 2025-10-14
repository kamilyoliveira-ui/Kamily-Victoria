package application.view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class Formulario_Controller {
	@FXML
    private TableColumn<?, ?> Col_Descricao;

    @FXML
    private TableColumn<?, ?> Col_id;

    @FXML
    private AnchorPane Form_Cadastro;

    @FXML
    private Button btn_cancelar;

    @FXML
    private Button btn_editar;

    @FXML
    private Button btn_excluir;

    @FXML
    private Button btn_novo;

    @FXML
    private Button btn_sair;

    @FXML
    private Button btn_salvar;

    @FXML
    private TableView<?> tab_Dados;

    @FXML
    private TextField txt_Buscar;
    
    public int statusForm;
    
    @FXML
    public void Sair() {
    	try {
    		/*PEGA A CENA DA JANELA ATUAL*/
    		Stage stage = (Stage) btn_sair.getScene().getWindow();
    		/*LOCALIZA O FORM*/
    		AnchorPane form = (AnchorPane) stage.getScene().lookup("#Form_Principal");
    		
    		/*CARREGA INICIO SISTEMA*/
    		Parent fxml = FXMLLoader.load(getClass().getResource("Plano_Fundo.fxml"));
    		form.getChildren().setAll(fxml);
    		
    		form.setTopAnchor(fxml, 0.0);
    		form.setBottomAnchor(fxml, 0.0);
    		form.setLeftAnchor(fxml, 0.0);
    		form.setRightAnchor(fxml, 0.0);
    		
    		stage.setTitle("Sistema | Página Inicial");
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    
    @FXML
    public void initialize() {//MÉTODO INITIALIZE();
    	
    	btn_sair.setOnAction(e->{Sair();});
    	
    	Form_Cadastro.sceneProperty().addListener((obs, oldScene, newScene)->{ 
    		if(newScene != null) {
    			newScene.setOnKeyPressed(e->{ 
    				KeyCode key = e.getCode();
    				
    				switch(key) {
    				case ESCAPE:
    					Sair();
    					break;
    					default:
    						break;
    				}
    				});
    		}
    	});    
    }
    
    private void habilitaCampos(boolean status) {
    	for(javafx.scene.Node  node: Form_Cadastro.getChildren()) {
    		if(node instanceof TextField) {
    			((TextField) node).setDisable(!status);
    		}
    	}
    }
    private void limparCampos(){
    	for(javafx.scene.Node  node: Form_Cadastro.getChildren()) {
    		if(node instanceof TextField) {
    			((TextField) node).clear();
    		}
}
    }
    
    private void emEdicao(boolean status) {
    	if(!status) {
    		statusForm = 0;
    	}
    	 btn_novo.setDisable(status);
    	 btn_editar.setDisable(status);
    	 btn_excluir.setDisable(status);
    	 btn_cancelar.setDisable(status);
    	 btn_salvar.setDisable(status);
    	
    }
    
    protected void carregarDados(String id) {
    	
    }
    
}
