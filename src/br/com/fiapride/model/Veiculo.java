package br.com.fiapride.model;

public class Veiculo {

    private String dono;
    private String placa;
    private double combustivel;

    public Veiculo(String dono, String placa, double combustivel) {
        this.dono = dono;
        this.placa = placa;
        setCombustivel(combustivel);
    }

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getCombustivel() {
        return combustivel;
    }

    public void setCombustivel(double combustivel) {
        if (combustivel >= 0) {
            this.combustivel = combustivel;
        }
    }

    public void abastecer(double quantidade) {
        if (quantidade > 0) {
            combustivel += quantidade;
        }
    }

    public void consumir(double quantidade) {
        if (quantidade > 0 && combustivel >= quantidade) {
            combustivel -= quantidade;
        }
    }
}

