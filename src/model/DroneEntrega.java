package model;

import contract.Locacao;
import contract.Manutencao;
import exceptions.BateriaCriticaException;
import exceptions.CalcularValorException;
import exceptions.CapacidadeExcedidaException;

public class DroneEntrega extends Veiculo implements Manutencao, Locacao {

    private double capacidadeCarga;
    private double pesoCarga;

    public DroneEntrega() {
    }

    public DroneEntrega(String modelo, double autonomiaBateria, double capacidadeCarga) {

        super(modelo, autonomiaBateria);
        this.capacidadeCarga = capacidadeCarga;
    }

    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public double getPesoCarga() {
        return pesoCarga;
    }

    public void setPesoCarga(double pesoCarga) throws CapacidadeExcedidaException{
        if(pesoCarga > capacidadeCarga){
            throw new CapacidadeExcedidaException("A carga é pesada demais!");
        }

        this.pesoCarga = pesoCarga;
    }

    @Override
    public void realizarViagem(double distancia) throws BateriaCriticaException {
      double consumoNecessario = distancia * 5.0;

      if(getAutonomiaBateria() < consumoNecessario){
          throw new BateriaCriticaException("Bateria insuficiente para esta distância!");
      }

      double novoValor = getAutonomiaBateria() - consumoNecessario;

      setAutonomiaBateria(novoValor);

      System.out.println("Viagem realizada. Bateria restante: " + getAutonomiaBateria() + "%");

    }

    @Override
    public double calcularValorCorrida(double distancia) throws CalcularValorException {

        if(getPesoCarga() < 0 || distancia <= 0){
            throw new CalcularValorException("Calculo de viagem inválido(carga e distancia não apresentam valores válidos");
        }

        return (5 * getPesoCarga()) + (3 * distancia);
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
