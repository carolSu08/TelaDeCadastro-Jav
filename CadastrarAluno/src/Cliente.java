public class Cliente {
    private int id;
    private String nome;
    private String email;
    private String senha;
    private String genero;
    private boolean receberEmail;
    private boolean receberNotificacao;

    // getters e setters

    public int getId(){ return id;}

    public void setId(int id) {
        this.id = id;
    }

    public String getNome(){ return nome;}

    public void setNome(String nome){
        this.nome=nome;
    }

    public String getEmail(){ return email;}

    public void setEmail(String email) {
        this.email = email;

    }

    public String getSenha(){ return senha;}
    public void setSenha(String senha){
        this.senha = senha;
    }

    public String getGenero(){ return genero;}

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public boolean isReceberEmail(){ boolean receberEmail;}

    public void setReceberEmail(boolean receberEmail) {
        this.receberEmail = receberEmail;
    }

    public boolean isReceberNotificacao(){ return receberNotificacao;}

    public void setReceberNotificacao(boolean receberNotificacao) {
        this.receberNotificacao = receberNotificacao;
    }

}
