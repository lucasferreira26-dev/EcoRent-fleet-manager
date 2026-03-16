package contract;

public interface Manutencao {

    boolean marcarParaManutencao();
    double verificarAutonomiaBateria();
    void setDisponivel(boolean disponivel);
}
