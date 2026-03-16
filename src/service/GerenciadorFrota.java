package service;

import contract.Locacao;
import contract.Manutencao;
import exceptions.BateriaCriticaException;
import exceptions.CalcularValorException;
import exceptions.CapacidadeExcedidaException;
import exceptions.VeiculoIndisponivelException;
import model.*;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorFrota {

    private List<Alugado> alugados = new ArrayList<>();

    public boolean precisaManutenção(Manutencao veiculo) {
        if(veiculo.verificarAutonomiaBateria() < 20){
            veiculo.marcarParaManutencao();
            veiculo.setDisponivel(false);
            return true;
        }
        return false;
    }

    public void iniciarLocacao(Locacao veiculo, Usuario usuario) throws VeiculoIndisponivelException {

        if(!veiculo.isDisponivel()){
            throw new VeiculoIndisponivelException("O veiculo está indisponivel no momento");
        }

        veiculo.alugarVeiculo();

        Alugado alugado = new Alugado(usuario, veiculo);

        alugados.add(alugado);

        System.out.println("Veiculo alocado com sucesso!");
    }

    public void realizarViagem(Veiculo veiculo, double distancia) throws CapacidadeExcedidaException {
        veiculo.realizarViagem(distancia);
    }

    public double calcularValorCorrida(Veiculo veiculo, double distancia) throws CalcularValorException {

       boolean estaAlugado = false;

       for(Alugado alugado : alugados){
           if(alugado.getVeiculo().equals(veiculo)){
               estaAlugado = true;
               break;
           }
       }

       if(!estaAlugado){
           throw new CalcularValorException("O veiculo não foi alugado por isso não podemos calcular o valor da viagem");
       }

       return veiculo.calcularValorCorrida(distancia);
    }
}
