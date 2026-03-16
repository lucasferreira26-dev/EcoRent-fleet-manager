import exceptions.*;
import model.*;
import service.GerenciadorFrota;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Usuario usuario = new Usuario("Lucas", "99999-8888", "Lucas@gmail.com");

    CarroEletrico carroEletrico = new CarroEletrico("Renault Kwid", 100, 5);

    DroneEntrega droneEntrega = new DroneEntrega("DJI FlyCart 30", 100, 30);

    Patinete patinete = new Patinete("Foston S09 Pro", 100, 35);
    patinete.setTempoDeUso(10);

    GerenciadorFrota gerenciadorFrota = new GerenciadorFrota();

    // Primeiro teste: tudo ok, veiculo não precisa de manutenão, tem bateria suficiente, está disponivel, distancia ok para calcular valor
    try{
        if(!gerenciadorFrota.precisaManutenção(carroEletrico) && carroEletrico.isDisponivel()){
            System.out.println("Veiculo liberado para locação");

            gerenciadorFrota.iniciarLocacao(carroEletrico,usuario);

            gerenciadorFrota.realizarViagem(carroEletrico, 20);

            double valor = gerenciadorFrota.calcularValorCorrida(carroEletrico,20);

            System.out.println("Valor da viagem: R$" + valor);
        } else {
            System.out.println("O veiculo precisa de manutenção ou está indisponvel no momemto");
        }

    } catch (BateriaCriticaException | CalcularValorException | CapacidadeExcedidaException | VeiculoEmManutencaoException |
             VeiculoIndisponivelException e){
        System.out.println(e.getMessage());
    }

    // Testando a disponibilidade do veiculo: uma vez que já foi alocado ele deve ficar indisponivel;
    try{
        if(!gerenciadorFrota.precisaManutenção(carroEletrico) && carroEletrico.isDisponivel()){
            System.out.println("Veiculo liberado para locação");

            gerenciadorFrota.iniciarLocacao(carroEletrico,usuario);

            gerenciadorFrota.realizarViagem(carroEletrico, 20);

            double valor = gerenciadorFrota.calcularValorCorrida(carroEletrico,20);

            System.out.println("Valor da viagem: R$" + valor);
        } else {
            System.out.println("O veiculo precisa de manutenção ou está indisponvel no momemto");
        }

    } catch (BateriaCriticaException | CalcularValorException | CapacidadeExcedidaException | VeiculoEmManutencaoException |
             VeiculoIndisponivelException e){
        System.out.println(e.getMessage());
    }

    // Testando a exceção do peso da carga de um drone
    droneEntrega.setPesoCarga(31);
    try{
        if(!gerenciadorFrota.precisaManutenção(droneEntrega) && droneEntrega.isDisponivel()){
            System.out.println("Veiculo liberado para locação");

            gerenciadorFrota.iniciarLocacao(droneEntrega,usuario);

            gerenciadorFrota.realizarViagem(droneEntrega, 20);

            double valor = gerenciadorFrota.calcularValorCorrida(droneEntrega,20);

            System.out.println("Valor da viagem: R$" + valor);
        } else {
            System.out.println("O veiculo precisa de manutenção ou está indisponvel no momemto");
        }

    } catch (BateriaCriticaException | CalcularValorException | CapacidadeExcedidaException | VeiculoEmManutencaoException |
             VeiculoIndisponivelException e){
        System.out.println(e.getMessage());
    }
}
