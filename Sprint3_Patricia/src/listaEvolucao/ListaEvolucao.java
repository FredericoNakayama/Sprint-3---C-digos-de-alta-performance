package listaEvolucao;

import colaborador.Colaborador;
import no.No;

public class ListaEvolucao {
    private No inicio;

    public ListaEvolucao() {
        this.inicio = null;
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public void inserir(Colaborador colaborador) {
        No novo = new No(colaborador);
        if (inicio == null || colaborador.getNota() < inicio.getColaborador().getNota() || colaborador.getNota() == inicio.getColaborador().getNota() && colaborador.getId() < inicio.getColaborador().getId()) {
            novo.setProximo(inicio);
            inicio = novo;
        } else {
            No atual = inicio;
            while (atual.getProximo() != null && (atual.getProximo().getColaborador().getNota() < colaborador.getNota() || (atual.getProximo().getColaborador().getNota() == colaborador.getNota() && atual.getProximo().getColaborador().getId() < colaborador.getId()))) {
                atual = atual.getProximo();
            }
            novo.setProximo(atual.getProximo());
            atual.setProximo(novo);
        }
    }

    public void mostrarPiores(int quantidade) {
        if (estaVazia()) {
            System.out.println("A lista está vazia");
        }

        No atual = inicio;
        int cont = 0;

        while (atual != null && cont < quantidade) {
            Colaborador colaborador = atual.getColaborador();
            System.out.println(colaborador);
            atual = atual.getProximo();
            cont++;
        }
    }

    public Colaborador removerPorId(int id) {
        if (estaVazia()) {
            System.out.println("A lista esta vazia");
            return null;
        }

        if (inicio.getColaborador().getId() == id) {
            Colaborador colaboradorRemovido = inicio.getColaborador();
            inicio = inicio.getProximo();
            return colaboradorRemovido;
        }

        No atual = inicio;

        while (atual.getProximo() != null && atual.getProximo().getColaborador().getId() != id) {
            atual = atual.getProximo();
        }

        if (atual.getProximo() != null) {
            Colaborador colaboradorRemovido = atual.getProximo().getColaborador();
            atual.setProximo(atual.getProximo().getProximo());
            return colaboradorRemovido;
        }
        return null;
    }

    public void mostrarTodos() {
        if (estaVazia()) {
            System.out.println("A lista esta vazia");
        }
        No atual = inicio;
        while (atual != null) {
            System.out.println(atual.getColaborador());
            atual = atual.getProximo();
        }
    }
}