package model;

import contract.Locacao;

public class Alugado {

    private Usuario usuario;
    private Locacao veiculo;
    private boolean ativo;

    public Alugado(Usuario usuario, Locacao veiculo) {
        this.usuario = usuario;
        this.veiculo = veiculo;
        this.ativo = true;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Locacao getVeiculo() {
        return veiculo;
    }

    public boolean isAtivo() {
        return ativo;
    }
}
