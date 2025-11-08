package application.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import application.model.Usuarios_Model;
import application.util.Conexao;

public class Usuarios_Dao {

		
		//LISTAR
		
		public List<Usuarios_Model> listarUsuarios(String desc){
			Connection conn = null;
			PreparedStatement query=null;
			ResultSet resultado=null;
			
			List <Usuarios_Model> Usuarios = new ArrayList <Usuarios_Model>();
			try {
				conn=Conexao.getConnection();
				if(conn==null) return Usuarios;
				String sql="select * from usuarios";
				
				if(desc!=null && !desc.isEmpty()) {
					sql="select *from usuarios where nome like ?";
					query=conn.prepareStatement(sql);
					query.setString(1, "%"+ desc +"%");
				} else {
					query=conn.prepareStatement(sql);
				}
				
				resultado = query.executeQuery();
				
				while(resultado.next()) {
					Usuarios_Model f = new Usuarios_Model(
							resultado.getInt("id"),
							resultado.getString("nome"),
							resultado.getString("data_nascimento"),
							resultado.getString("genero"),
							resultado.getString("cpf"),
							resultado.getString("rg"),
							resultado.getString("telefone"),
							resultado.getString("contato"),
							resultado.getString("email"),
							resultado.getString("confirmar_email"),
							resultado.getString("senha"),
							resultado.getString("confirmar_senha")
							);
					f.setId(resultado.getInt("id"));
					f.setNome(resultado.getString("nome"));
					f.setData_nascimento(resultado.getString("data_nascimento"));
					f.setGenero(resultado.getString("genero"));
					f.setCpf(resultado.getString("cpf"));
					f.setRg(resultado.getString("rg"));
					f.setTelefone(resultado.getString("telefone"));
					f.setContato(resultado.getString("contato"));
					f.setEmail(resultado.getString("email"));
					f.setConfirmar_email(resultado.getString("confirmar_email"));
					f.setSenha(resultado.getString("senha"));
					f.setConfirmar_senha(resultado.getString("confirmar_senha"));
					Usuarios.add(f);
				}
				
			} catch(Exception e) {
				e.printStackTrace();
			}
			return Usuarios;
		}
		
		//INSERT
		public boolean inserirUsuarios(Usuarios_Model f) {
			Connection conn=null;
			PreparedStatement query = null;
			try {
			conn=Conexao.getConnection();
			String sql="insert usuarios"+
			"(nome,data_nascimento,genero,cpf,rg,telefone,contato,email,confirmar_email,senha,confirmar_senha)"+
			" values (?,?,?,?,?,?,?,?,?,?,?,now(),null)";
			
			query=conn.prepareStatement(sql);
			query.setString(1, f.getNome());
			query.setString(2, f.getData_nascimento());
			query.setString(3, f.getGenero());
			query.setString(4, f.getCpf());
			query.setString(5, f.getRg());
			query.setString(6, f.getTelefone());
			query.setString(7, f.getContato());
			query.setString(8, f.getEmail());
			query.setString(9, f.getConfirmar_email());
			query.setString(10, f.getSenha());
			query.setString(11, f.getConfirmar_senha());
			
			int insert = query.executeUpdate();
			
			return insert>0;
			
			}catch(Exception e ) {
				e.printStackTrace();
			return false;
			}			
			
		}
		
		//UPDATE
		public boolean atualizarUsuarios(Usuarios_Model f) {
			Connection conn=null;
			PreparedStatement query = null;
			try {
			conn=Conexao.getConnection();
			String sql="update usuarios set nome=?, data_nascimento=?, genero=?, cpf=?, rg=?, telefone=?,"+
			"contato=?, email=?, confirmar_email=?, senha=?, confirmar_senha=?, where id=?";
			
			query=conn.prepareStatement(sql);
			query.setString(1, f.getNome());
			query.setString(2, f.getData_nascimento());
			query.setString(3, f.getGenero());
			query.setString(4, f.getCpf());
			query.setString(5, f.getRg());
			query.setString(6, f.getTelefone());
			query.setString(7, f.getContato());
			query.setString(8, f.getEmail());
			query.setString(9, f.getConfirmar_email());
			query.setString(10, f.getSenha());
			query.setString(10, f.getConfirmar_senha());
			query.setInt(11, f.getId());
			
			int update = query.executeUpdate();
			
			return update>0;
			
			}catch(Exception e ) {
				e.printStackTrace();
			return false;
			}		
		}
		
		//DELETE
		public boolean excluirUsuarios(int id) {
			Connection conn = null;
			PreparedStatement query = null;
			
			try {
				conn=Conexao.getConnection();
				
				String sql="delete from usuarios where id=?";
				query=conn.prepareStatement(sql);
				query.setInt(1, id);
				
				int delete = query.executeUpdate();
				
				return delete>1;
				
			}catch (Exception e) {
				e.printStackTrace();
				return false;
			}
		
		
	}
}

