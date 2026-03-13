package charityforlife;

public class Voluntario {

    private int id;
    private String nome;
    private String email;
    private String telefone;
    private String tipoInteresse;
    private String disponibilidade;
    private String cpf;
    private String endereco; // Novo campo

    // Construtor atualizado
    public Voluntario(int id, String nome, String email, String telefone, String tipoInteresse, String disponibilidade, String cpf, String endereco) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.tipoInteresse = tipoInteresse;
        this.disponibilidade = disponibilidade;
        this.cpf = cpf;
        this.endereco = endereco;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getTipoInteresse() { return tipoInteresse; }
    public void setTipoInteresse(String tipoInteresse) { this.tipoInteresse = tipoInteresse; }

    public String getDisponibilidade() { return disponibilidade; }
    public void setDisponibilidade(String disponibilidade) { this.disponibilidade = disponibilidade; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
}