package application.model;

import java.util.Date;

public class Usuarios_Model {

    private int id;
    private String nome;
    private String data_nascimento;
    private String genero;
    private String cpf;
    private String rg;
    private String telefone;
    private String contato;
    private String email;
    private String confirmar_email;
    private String senha;
    private String confirmar_senha;

    // 🔹 Construtor completo
    public Usuarios_Model(
            int id,
            String nome,
            String data_nascimento,
            String genero,
            String cpf,
            String rg,
            String telefone,
            String contato,
            String email,
            String confirmar_email,
            String senha,
            String confirmar_senha
    ) {
        this.id = id;
        this.nome = nome;
        this.data_nascimento = data_nascimento;
        this.genero = genero;
        this.cpf = cpf;
        this.rg = rg;
        this.telefone = telefone;
        this.contato = contato;
        this.email = email;
        this.confirmar_email = confirmar_email;
        this.senha = senha;
        this.confirmar_senha = confirmar_senha;
    }

    // 🔹 Construtor vazio (opcional, útil para uso com DAO e JavaFX)
    public Usuarios_Model() {}

    // 🔹 Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getData_nascimento() {
        return data_nascimento;
    }

    public void setData_nascimento(String data_nascimento) {
        this.data_nascimento = data_nascimento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getRg() {
        return rg;
    }

    public void setRg(String rg) {
        this.rg = rg;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getConfirmar_email() {
        return confirmar_email;
    }

    public void setConfirmar_email(String confirmar_email) {
        this.confirmar_email = confirmar_email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getConfirmar_senha() {
        return confirmar_senha;
    }

    public void setConfirmar_senha(String confirmar_senha) {
        this.confirmar_senha = confirmar_senha;
    }

}

