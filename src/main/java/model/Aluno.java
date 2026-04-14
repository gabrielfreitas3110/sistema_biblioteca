package model;

public class Aluno extends Usuario {

    public Aluno() {
    }

    public Aluno(Long id, String nome, String email, String tipo) {
        super(id, nome, email, tipo);
    }

    @Override
    public int getPrazoEmprestimoDias() {
        return 7;
    }

    @Override
    public int getLimiteEmprestimos() {
        return 1;
    }

    public Usuario getUsuario() {
        return this.getUsuario();
    }

}
