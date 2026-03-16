package model;

import contract.Locacao;
import contract.Manutencao;
import exceptions.BateriaCriticaException;
import exceptions.CalcularValorException;

public class CarroEletrico extends Veiculo implements Manutencao, Locacao {

    private int capacidadePassageiros;

    public CarroEletrico() {
    }

    public CarroEletrico(String modelo, double autonomiaBateria, int capacidadePassageiros) {
        super(modelo, autonomiaBateria);
        this.capacidadePassageiros = capacidadePassageiros;
    }

    public int getCapacidadePassageiros() {
        return capacidadePassageiros;
    }

    @Override
    public void realizarViagem(double distancia) throws BateriaCriticaException{
        double consumoNecessario = distancia * 0.2;

        if (getAutonomiaBateria() < consumoNecessario) {
            throw new BateriaCriticaException("Bateria insuficiente para esta distância!");
        }

        double novoValor = getAutonomiaBateria() - consumoNecessario;

        setAutonomiaBateria(novoValor);

        System.out.println("Viagem realizada. Bateria restante: " + getAutonomiaBateria() + "%");
    }

    @Override
    public double calcularValorCorrida(double distancia) throws CalcularValorException {
        if(distancia <= 0){
            throw new CalcularValorException("Calculo do valor inválido(a distância informada não condiz com a viagem)");
        }
        return 10 + (2.00 * distancia);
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
