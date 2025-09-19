package modelo;

public class Usuario {
    private int id;
    private String nomeCompleto;
    private String email;
    private String telefone;
    private int idade;
    private String genero;
    private String cidade;
    private String estado;
    private String cursoInteresse;


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getCursoInteresse() { return cursoInteresse; }
    public void setCursoInteresse(String cursoInteresse) { this.cursoInteresse = cursoInteresse; }
}
