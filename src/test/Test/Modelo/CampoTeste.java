package Test.Modelo;

import Excecao.ExplosaoException;
import Modelo.Campo;
import Modelo.Tabuleiro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CampoTeste {
    private Campo campo;

    @BeforeEach // para cada metodo ira adicionar esse metodo antes
    void iniciarCampos (){
        campo = new Campo(3, 3);
    }

    @Test
    void testeVizinhoDistancia1Esquerda () {
        Campo vizinhoEsquerda = new Campo(3, 2);
        boolean resultadoEsquerda = campo.addVizinho(vizinhoEsquerda);

        assertTrue(resultadoEsquerda);
    }

    @Test
    void testeVizinhoDistancia1Direita () {
        Campo vizinhoDireita = new Campo(3, 4);
        boolean resultadoDireita = campo.addVizinho(vizinhoDireita);

        assertTrue(resultadoDireita);
    }

    @Test
    void testeVizinhoDistancia1EmCima () {
        Campo vizinhoEmCima = new Campo(2, 3);
        boolean resultadovizinhoEmCima = campo.addVizinho(vizinhoEmCima);

        assertTrue(resultadovizinhoEmCima);
    }

    @Test
    void testeVizinhoDistancia1Embaixo () {
        Campo vizinhoEmbaixo = new Campo(4, 3);
        boolean resultadovizinhoEmbaixo = campo.addVizinho(vizinhoEmbaixo);

        assertTrue(resultadovizinhoEmbaixo);
    }

    @Test
    void testeVizinhoDistancia2 () {
        Campo vizinho = new Campo(2, 2);
        boolean resultadovizinho = campo.addVizinho(vizinho);

        assertTrue(resultadovizinho);
    }

    @Test
    void testeNaoVizinho () {
        Campo vizinho = new Campo(1, 1);
        boolean resultadovizinho = campo.addVizinho(vizinho);

        assertFalse(resultadovizinho);
    }

    @Test
    void testeValorPadraoAtributoMarcado (){
        assertFalse(campo.isMarcado());
    }

    @Test
    void testeAlternarMarcacao (){
        campo.alternarMarcacao();
        assertTrue(campo.isMarcado());
    }

    @Test
    void testeAlternarMarcacaoDuasChamadas (){
        campo.alternarMarcacao();
        campo.alternarMarcacao();
        assertFalse(campo.isMarcado());
    }

    @Test
    void testeAbrirCampoNaoMinadoNaoMarcado (){
        assertTrue(campo.abrir());
    }

    @Test
    void testeAbrirMinadoMarcado (){
        campo.alternarMarcacao();
        campo.minar();
        assertFalse(campo.abrir());
    }

    @Test
    void testeAbrirMinadoNaoMarcado (){
        campo.minar();

        assertThrows(ExplosaoException.class, () -> {
            campo.abrir();
        });
    }

    @Test
    void testeAbrirComVizinhos1 (){
        Campo campo11 = new Campo(2, 2);
        Campo campo22 = new Campo(1, 1);

        campo22.addVizinho(campo11);

        campo.abrir();

        assertFalse(campo22.isAberto() && campo11.isAberto());
    }

    @Test
    void testeAbrirComVizinhos2 (){
        Campo campo11 = new Campo(1, 1);
        Campo campo12 = new Campo(1, 1);
        campo12.minar();

        Campo campo22 = new Campo(2,2);
        campo22.addVizinho(campo11);
        campo22.addVizinho(campo12);

        campo.addVizinho(campo22);
        campo.abrir();

        assertTrue(campo22.isAberto() && campo11.isFechado());
    }

    @Test
    void reinicio (){
        Campo campo1 = new Campo(1, 1);
        campo.reiniciar();
        assertTrue(!campo1.isMarcado());
        assertTrue(!campo1.isAberto());
    }
}
