package model;

public abstract class Usuario extends Pessoa {

    // id, nome, email, tipo
    private String email;
    private String tipo;

    public abstract int getPrazoEmprestimoDias();
    public abstract int getLimiteEmprestimos();

    public Usuario() {
    }

    public Usuario(Long id, String nome, String email, String tipo) {
        super(id, nome);
        this.email = email;
        this.tipo = tipo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "email='" + email + '\'' +
                ", tipo='" + tipo + '\'' +
                ", id='" + getId() + '\'' +
                ", nome='" + getNome() + '\'' +
                '}';
    }
}
