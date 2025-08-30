package no;

import colaborador.Colaborador;

public class No {
    Colaborador colaborador;
    No proximo;
    public No(Colaborador colaborador) {
        this.colaborador = colaborador;
        this.proximo = null;
    }

    public Colaborador getColaborador() {
        return colaborador;
    }

    public No getProximo() {
        return proximo;
    }

    public void setProximo(No proximo) {
        this.proximo = proximo;
    }
}
