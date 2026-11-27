package model;

public class compte {
    private String numero;
    private double solde;
    private int id_proprietare;

    public compte(String numero, double solde, int id_proprietare) {
        this.numero = numero;
        this.solde = solde;
        this.id_proprietare = id_proprietare;
    }
    public String getNumero() {
        return numero;
    }

    public double getSolde() {
        return solde;
    }

    public int getId_proprietare() {
        return id_proprietare;
    }
}
