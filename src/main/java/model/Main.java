package model;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Aluno a1 = new Aluno();
        a1.setId(1L);
        a1.setNome("Gabriel");
        a1.setEmail("gabriel.freitas3110@gmail.com");
        a1.setTipo("Aluno");

        Aluno a2 = new Aluno(2L, "Leandro", "leandro@gmail.com", "Aluno");

        Professor p1 = new Professor();
        p1.setId(3L);
        p1.setNome("Enoch");
        p1.setEmail("enoch@gmail.com");
        p1.setTipo("Professor");

        Professor p2 = new Professor(4L, "Jander", "jander@gmail.com", "Professor");

        Autor autor = new Autor();
        autor.setId(5L);
        autor.setNome("Clarice Lispector");
        autor.setNacionalidade("Brasileira");

        Livro l1 = new Livro();
        l1.setId(1L);
        l1.setAutor(autor);
        l1.setTitulo("A hora da estrela");
        l1.setAnoPublicacao(1977);
        l1.setIsbn("ISBN-13 978-8532508126");
        l1.setQuantidadeDisponivel(10);

        System.out.println(l1);

        //---------Emprestimo 1-----------------
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setId(1L);
        //emprestimo.setDataEmprestimo(LocalDate.of(2026, 04, 13));
        emprestimo.setDataEmprestimo(LocalDate.now());

        LocalDate dataDevolucao = emprestimo.getDataEmprestimo().plusDays(a1.getPrazoEmprestimoDias());
        emprestimo.setDataDevolucao(dataDevolucao);
        emprestimo.setUsuario(a1);

        l1.emprestarLivro();
        emprestimo.setLivro(l1);

        System.out.println(l1);

        //---------Emprestimo 2-----------------
        Emprestimo emprestimo2 = new Emprestimo();
        emprestimo2.setId(2L);
        emprestimo2.setDataEmprestimo(LocalDate.now());

        LocalDate dataDevolucao2 = emprestimo.getDataEmprestimo().plusDays(p1.getPrazoEmprestimoDias());
        emprestimo2.setDataDevolucao(dataDevolucao2);
        emprestimo2.setUsuario(p1);

        l1.emprestarLivro();
        emprestimo2.setLivro(l1);

        System.out.println(a1);//sout
        System.out.println(a2);
        System.out.println(p1);
        System.out.println(p2);

        System.out.println(autor);
        System.out.println(l1);

        System.out.println(emprestimo);
        System.out.println(emprestimo2);

    }
}
