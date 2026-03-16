package model;

public abstract class Veiculo {
    private static int contador = 0;

    private int id;
    private String modelo;
    private double autonomiaBateria;
    private boolean disponivel;

    public Veiculo() {
    }

    public Veiculo(String modelo, double autonomiaBateria) {
        this.id = ++contador;
        this.modelo = modelo;
        this.autonomiaBateria = autonomiaBateria;
        this.disponivel = true;
    }

    public String getModelo() {
        return modelo;
    }

    public double getAutonomiaBateria() {
        return autonomiaBateria;
    }

    public void setAutonomiaBateria(double autonomiaBateria) {
        this.autonomiaBateria = autonomiaBateria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public abstract void realizarViagem(double distancia);

    public abstract double calcularValorCorrida(double distancia);

    @Override
    public String toString() {
        return "Veiculo{" +
                "id=" + id +
                ", modelo='" + modelo + '\'' +
                ", autonomiaBateria=" + autonomiaBateria +
                '}';
    }
}
