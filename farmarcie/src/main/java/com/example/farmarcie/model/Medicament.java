/** Clasa pentru modelul Medicament
 * @author Popa Mihai
 * @version 28 Decembrie 2024
 */


package com.example.farmarcie.model;

public class Medicament {
    private int idMedicament;
    private String nume;
    private String substantaActiva;
    private String forma;
    private int doza;
    private double pret;
    private int idProducator;
    private String numeProducator;
    private boolean isDispobibil;

    public int getIdMedicament() {
        return idMedicament;
    }

    public void setIdMedicament(int idMedicament) {
        this.idMedicament = idMedicament;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getSubstantaActiva() {
        return substantaActiva;
    }

    public void setSubstantaActiva(String substantaActiva) {
        this.substantaActiva = substantaActiva;
    }

    public String getForma() {
        return forma;
    }

    public void setForma(String forma) {
        this.forma = forma;
    }

    public int getDoza() {
        return doza;
    }

    public void setDoza(int doza) {
        this.doza = doza;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public int getIdProducator() {
        return idProducator;
    }

    public void setIdProducator(int idProducator) {
        this.idProducator = idProducator;
    }

    public String getNumeProducator() {
        return numeProducator;
    }

    public void setNumeProducator(String numeProducator) {
        this.numeProducator = numeProducator;
    }

    public boolean isDispobibil() {
        return isDispobibil;
    }

    public void setDispobibil(boolean dispobibil) {
        isDispobibil = dispobibil;
    }

    public Medicament(int idMedicament, String nume, String substantaActiva,
                      String forma, int doza, double pret,
                      int idProducator, String numeProducator, boolean isDispobibil) {
        this.idMedicament = idMedicament;
        this.nume = nume;
        this.substantaActiva = substantaActiva;
        this.forma = forma;
        this.doza = doza;
        this.pret = pret;
        this.idProducator = idProducator;
        this.numeProducator = numeProducator;
        this.isDispobibil = isDispobibil;
    }

    public Medicament(String nume, String substantaActiva, String forma, int doza, double pret, int idProducator) {
        this.nume = nume;
        this.substantaActiva = substantaActiva;
        this.forma = forma;
        this.doza = doza;
        this.pret = pret;
        this.idProducator = idProducator;
    }
}
