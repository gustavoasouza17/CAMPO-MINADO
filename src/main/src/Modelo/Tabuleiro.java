package Modelo;

import Excecao.ExplosaoException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Tabuleiro {

    private int qtdLinhas;
    private int qtdColunas;
    private int qtdMinas;

    private List<Campo> campos = new ArrayList<>();

    public Tabuleiro(int qtdLinhas, int qtdColunas, int qtdMinas) {
        this.qtdLinhas = qtdLinhas;
        this.qtdColunas = qtdColunas;
        this.qtdMinas = qtdMinas;

        gerarCampos();
        associarVizinhos();
        sortearMinas();
    }

    private void gerarCampos() {
        for (int linha = 0; linha < qtdLinhas; linha++){
            for (int coluna = 0; coluna < qtdColunas; coluna++){
                campos.add(new Campo(linha, coluna));
            }
        }

    }

    private void associarVizinhos() {
        for (Campo c1: campos){
            for (Campo c2: campos){
                c1.addVizinho(c2);
            }
        }
    }

    private void sortearMinas() {
        long minasArmadas = 0;
        Predicate<Campo> minado = c-> c.isMinado();

        do {
            int qtdAleatoria = (int) (Math.random() * campos.size());
            campos.get(qtdAleatoria).minar();
            minasArmadas = campos.stream().filter(minado).count();
        } while (minasArmadas < qtdMinas);
    }

    public boolean objetivoAlcançado () {
        return campos.stream().allMatch(c -> c.objetivoAlcancado());
    }

    public void reiniciarJogo () {
        campos.stream().forEach(c -> c.reiniciar());
        sortearMinas();
    }

    public void abrir(int linha, int coluna) {
        try {
            campos.parallelStream()
                    .filter(c -> c.getLinha() == linha && c.getColuna() == coluna)
                    .findFirst()
                    .ifPresent(c -> c.abrir());
        } catch (ExplosaoException e) {
            campos.forEach(c -> c.setAberto(true));
            throw e;
        }
    }

    public void alternarMarcacao(int linha, int coluna) {
        campos.parallelStream()
                .filter(c -> c.getLinha() == linha && c.getColuna() == coluna)
                .findFirst()
                .ifPresent(c -> c.alternarMarcacao());
    }

         public String toString () {

        StringBuilder sb = new StringBuilder();

        sb.append("  ");
        for (int colunas = 0; colunas < qtdColunas; colunas++){
            sb.append(" ");
            sb.append(colunas);
            sb.append(" ");
        }

        sb.append("\n");

        int i = 0;
        for (int linha = 0; linha < qtdLinhas; linha++){
            sb.append(linha);
            sb.append(" ");
            for (int coluna = 0; coluna < qtdColunas; coluna++) {
                sb.append(" ");
                sb.append(campos.get(i));
                sb.append(" ");
                i++;
            }
            sb.append("\n");
        }

        return sb.toString();
    }


}
