package fahen.com.model;

public class Acesso {
    private Integer idAcesso;
    private String login;
    private String senha;
    private String ultimoAcesso;

    // Getters e Setters
    public Integer getIdAcesso() { return idAcesso; }
    public void setIdAcesso(Integer idAcesso) { this.idAcesso = idAcesso; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public String getUltimoAcesso() { return ultimoAcesso; }
    public void setUltimoAcesso(String ultimoAcesso) { this.ultimoAcesso = ultimoAcesso; }
}