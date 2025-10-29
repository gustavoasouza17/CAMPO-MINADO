package Visao;
import Excecao.ExplosaoException;
import Modelo.Tabuleiro;
import Excecao.SairException;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Scanner;

public class TabuleiroConsole {

    private Tabuleiro tabuleiro;
    private Scanner sc = new Scanner(System.in);

    public TabuleiroConsole (Tabuleiro tabuleiro) {
        this.tabuleiro = tabuleiro;

        executarJogo();
    }

    private void executarJogo() {

        cicloDoJogo();

        try {
            boolean continuar = true;

            while (continuar){
                System.out.println("Outra partida? (S/n)");
                String resposta = sc.nextLine();

                if (resposta.equalsIgnoreCase("n")){
                    continuar = false;
                } else {
                    tabuleiro.reiniciarJogo();
                    cicloDoJogo();
                }
            }
        } catch (SairException e){
            System.out.println("Tchau!!!");
        } finally {
            sc.close();
        }
    }

    private void cicloDoJogo() {
        try {

            while (!tabuleiro.objetivoAlcançado()) {
                System.out.println(tabuleiro.toString()); //toString é a forma explicita (n é necessario)

                String digitado = capturarValorDigitado("Digite (X, Y): ");

                Iterator<Integer> xy = Arrays.stream(digitado.split(","))
                        .map(e -> Integer.parseInt(e.trim()))
                        .iterator();

                digitado = capturarValorDigitado("1 - abrir | 2 - (Des)Marcar");

                if ("1".equals(digitado)){
                    tabuleiro.abrir(xy.next(), xy.next());
                } else if ("2".equals(digitado)) {
                    tabuleiro.alternarMarcacao(xy.next(), xy.next());
                }
            }

            System.out.println(tabuleiro);
            System.out.println("Você ganhou!");
        } catch (ExplosaoException e) {
            System.out.println(tabuleiro);
            System.out.println("Você perdeu!");
        }

    }

    private String capturarValorDigitado (String texto) {
        System.out.println(texto);
        String digitado = sc.nextLine();

        if ("sair".equalsIgnoreCase(digitado)){
            throw new SairException();
        }

        return digitado;

    }
}
