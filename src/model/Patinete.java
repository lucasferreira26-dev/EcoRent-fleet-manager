package model;

import contract.Locacao;
import contract.Manutencao;
import exceptions.BateriaCriticaException;
import exceptions.CalcularValorException;

public class Patinete extends Veiculo implements Manutencao, Locacao {

    private double limiteVelocidade;
    private double tempoDeUso;

    public Patinete() {
    }

    public Patinete(String modelo, double autonomiaBateria, double limiteVelocidade) {
        super(modelo, autonomiaBateria);
        this.limiteVelocidade = limiteVelocidade;
    }

    public double getLimiteVelocidade() {
        return limiteVelocidade;
    }

    public double getTempoDeUso() {
        return tempoDeUso;
    }

    public void setTempoDeUso(double tempoDeUso) {
        this.tempoDeUso = tempoDeUso;
    }

    @Override
    public void realizarViagem(double distancia) throws BateriaCriticaException {
       double consumoNecessario = distancia * 1.5;

       if(getAutonomiaBateria() < consumoNecessario){
           throw new BateriaCriticaException("Bateria insuficiente para esta distância!");
       }

       double novoValor = getAutonomiaBateria() - consumoNecessario;

       setAutonomiaBateria(novoValor);

       System.out.println("Viagem realizada. Bateria restante: " + getAutonomiaBateria() + "%");
    }

    @Override
    public double calcularValorCorrida(double distancia) throws CalcularValorException {
        if(getTempoDeUso() <= 0){
            throw new CalcularValorException("Calculo do valor inválido(o tempo não apresenta um valor válido");
        }
        return 1 * getTempoDeUso();
    }


    @Override
    public boolean marcarParaManutencao() {
        return true;
    }

    @Override
    public double verificarAutonomiaBateria() {
        return getAutonomiaBateria();
    }

    @Override
    public void alugarVeiculo() {
        setDisponivel(false);
    }
}
