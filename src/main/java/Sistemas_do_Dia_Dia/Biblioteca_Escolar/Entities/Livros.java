package Sistemas_do_Dia_Dia.Biblioteca_Escolar.Entities;

import Sistemas_do_Dia_Dia.Biblioteca_Escolar.Enums.StatusLivro;

public class Livros {
    private String[] nomeLivro;
    private int[] idLivro;
    private StatusLivro[] disponivel;
    private int livroAtual;

    public Livros() {
        this.nomeLivro = new String[]{"Harry potter", "Batman", "Diario de um banana", "Vidas Secas"};
        this.idLivro = new int[]{1, 2, 3, 4};
        this.disponivel = new StatusLivro[]{
                StatusLivro.DISPONIVEL,
                StatusLivro.INDISPONIVEL,
                StatusLivro.DISPONIVEL,
                StatusLivro.INDISPONIVEL
        };
    }

    public StatusLivro verificarIdDoLivro(int id) {
        for (int i=0; i<idLivro.length; i++) {
            if (id == idLivro[i]) {
                livroAtual = i;
                return StatusLivro.ENCONTRADO;
            }
        }
        return StatusLivro.INDISPONIVEL;
    }

    public StatusLivro livroDisponivel() {
        return disponivel[livroAtual];
    }
}