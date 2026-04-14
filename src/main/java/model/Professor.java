package model;

public class Professor extends Usuario {

    public Professor() {
    }

    public Professor(Long id, String nome, String email, String tipo) {
        super(id, nome, email, tipo);
    }

    @Override
    public int getPrazoEmprestimoDias() {
        return 14;
    }

    @Override
    public int getLimiteEmprestimos() {
        return 3;
    }


}
