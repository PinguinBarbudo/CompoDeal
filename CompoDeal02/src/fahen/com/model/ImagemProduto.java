package fahen.com.model;

public class ImagemProduto {
    private Integer idImagem;
    private String descricao;
    private byte[] caminhoImagem; // armazenado como BLOB

    // Getters e Setters
    public Integer getIdImagem() { return idImagem; }
    public void setIdImagem(Integer idImagem) { this.idImagem = idImagem; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public byte[] getCaminhoImagem() { return caminhoImagem; }
    public void setCaminhoImagem(byte[] caminhoImagem) { this.caminhoImagem = caminhoImagem; }
}