package application.view;

import java.util.Date;
import java.util.List;

import application.dao.Usuarios_Dao;
import application.model.Usuarios_Model;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class Usuarios_Controller extends Formulario_Controller {

	 @FXML
	    private TableColumn<Usuarios_Model,String> Col_Descricao;

	    @FXML
	    private TableColumn<Usuarios_Model, Integer> Col_id;

	    @FXML
	    private TextField Confirmar_email;

	    @FXML
	    private TextField Confirmar_senha;
	    
	    @FXML
	    private TextField Contato;

	    @FXML
	    private TextField Cpf;

	    @FXML
	    private TextField Genero;

	    @FXML
	    private TextField Nome;

	    @FXML
	    private TextField Rg;

	    @FXML
	    private TextField Telefone;

	    @FXML
	    private TextField data_nascimento;

	    @FXML
	    private TextField email;

	    @FXML
	    private TextField senha;

	    @FXML
	    private TableView<Usuarios_Model> tab_Dados;


	//@FXML protected TableColumn<Usuarios_Model, Integer> Col_id;
	private ObservableList<Usuarios_Model> usuariosList;

	@FXML
	public void initialize() {
		super.init();
		Col_id.setCellValueFactory(
				data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());

		Col_Descricao
				.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNome()));

		carregarDados(null);

		// IDENTIFICA A SELEÇÃO NA TABLE VIEW E ATUALIZA OS DADOS NOS CAMPOS DO
		// FORMULARIO
		tab_Dados.getSelectionModel().selectedItemProperty().addListener((obs, selecao, novaSelecao) -> {
			if (novaSelecao != null) {
				Nome.setText(novaSelecao.getNome());
				data_nascimento.setText(novaSelecao.getData_nascimento().toString());
				Genero.setText(novaSelecao.getGenero());
				Cpf.setText(novaSelecao.getCpf());
				Rg.setText(novaSelecao.getRg());
				Telefone.setText(novaSelecao.getTelefone());
				Contato.setText(novaSelecao.getContato());
				email.setText(novaSelecao.getEmail());
				senha.setText(novaSelecao.getSenha());
				Confirmar_email.setText(novaSelecao.getConfirmar_email());
				Confirmar_senha.setText(novaSelecao.getConfirmar_senha());
			
			}
		});
		// tabDados.setFocusTraversable(true);
		// tabDados.requestFocus();
		Platform.runLater(() -> tab_Dados.requestFocus());

	}

	protected void carregarDados(String desc) {
		emEdicao(false);
		habilitaCampos(false);

		Usuarios_Dao dao = new Usuarios_Dao();
		List<Usuarios_Model> Usuarios = dao.listarUsuarios(desc);
		usuariosList = FXCollections.observableArrayList(Usuarios);
		tab_Dados.setItems(usuariosList);

		if (!usuariosList.isEmpty()) {
			tab_Dados.getSelectionModel().selectFirst();
			tab_Dados.getFocusModel();

			Usuarios_Model Usuarios1 = tab_Dados.getSelectionModel().getSelectedItem();
			if (Usuarios1 != null) {
				Nome.setText(Usuarios1.getNome());
				data_nascimento.setText(Usuarios1.getData_nascimento());
				Genero.setText(Usuarios1.getGenero());
				Cpf.setText(Usuarios1.getCpf());
				Rg.setText(Usuarios1.getRg());
				Telefone.setText(Usuarios1.getTelefone());
				Contato.setText(Usuarios1.getContato());
				email.setText(Usuarios1.getEmail());
				senha.setText(Usuarios1.getSenha());
				Confirmar_email.setText(Usuarios1.getConfirmar_email());
				Confirmar_senha.setText(Usuarios1.getConfirmar_senha());
			}
		}

	}
	
	@FXML protected void Salvar() {
		Usuarios_Dao dao = new Usuarios_Dao();
	try {	
		String nome=Nome.getText();
		String Data_nascimento=data_nascimento.getText();
		String genero=Genero.getText();
		String cpf=Cpf.getText();
		String rg=Rg.getText();
		String telefone=Telefone.getText();
		String contato=Contato.getText();
		String Email=email.getText();
		String Senha= senha.getText();
		String confirmar_email = Confirmar_email.getText();
		String confirmar_Senha = Confirmar_senha.getText();
		
		if(statusForm==1) {
			Usuarios_Model novoUsuarios=
					new Usuarios_Model(0,nome,Data_nascimento,genero,cpf,rg,telefone,contato,Email,Senha,confirmar_email,confirmar_Senha);
		boolean ok = dao.inserirUsuarios(novoUsuarios);
		
		if (ok) {
			//MENAGEM DE CADASTRO CONCLUIDO
		} else {
			//MENSAGEM DE ERRO AO CADASTRAR
		}
			
			
	} else if(statusForm==2) {
			int id=tab_Dados.getSelectionModel().getSelectedItem().getId();
			Usuarios_Model atualizaUsuarios = new Usuarios_Model(id,nome,cpf,
					rg,Senha,Data_nascimento,genero,telefone,contato, Email,null,null);
			boolean ok = dao.atualizarUsuarios(atualizaUsuarios);
					if (ok) {
						//MENSAGEM DE ALTERAÇÃO BEM SUCEDIDO
					} else {
						//MENSAGEM DE ERRO AO ATUALIZAR
					}
		} else {return;}
	}catch (Exception e) {
		e.printStackTrace();
		
	} finally {
		carregarDados(null);
	}
	}
	
	@FXML protected void Excluir() {
		Usuarios_Dao dao = new Usuarios_Dao();
		try {
		int id=tab_Dados.getSelectionModel().getSelectedItem().getId();
		boolean ok = dao.excluirUsuarios(id);
		
		if(ok) {
			//MENSAGEM DE EXCLUIDO COM SUCESSO
			
		} else {
			//MENSAGEM DE ERRO AO EXCLUIR
		}
		}finally {
			carregarDados(null);
		}
	}

}
