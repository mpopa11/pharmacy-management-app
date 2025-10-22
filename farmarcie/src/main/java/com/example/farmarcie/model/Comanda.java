/** Clasa pentru modelul Comanda
 * @author Popa Mihai
 * @version 10 Decembrie 2024
 */
package com.example.farmarcie.model;

import java.time.LocalDate;

public class Comanda {
    private int idComanda;
    private String codComanda;
    private int idAngajat;
    private String numeAngajat;
    private String prenumeAngajat;
    private int idDistribuitor;
    private String numeDistribuitor;
    private LocalDate dataComanda;
    private double cost;

    public Comanda(int idAngajat, int idDistribuitor, LocalDate dataComanda, double cost) {
        this.idAngajat = idAngajat;
        this.idDistribuitor = idDistribuitor;
        this.dataComanda = dataComanda;
        this.cost = cost;
    }

    public int getIdComanda() {
        return idComanda;
    }

    public void setIdComanda(int idComanda) {
        this.idComanda = idComanda;
    }

    public int getIdAngajat() {
        return idAngajat;
    }

    public void setIdAngajat(int idAngajat) {
        this.idAngajat = idAngajat;
    }

    public int getIdDistribuitor() {
        return idDistribuitor;
    }

    public void setIdDistribuitor(int idDistribuitor) {
        this.idDistribuitor = idDistribuitor;
    }

    public LocalDate getDataComanda() {
        return dataComanda;
    }

    public void setDataComanda(LocalDate dataComanda) {
        this.dataComanda = dataComanda;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getNumeAngajat() {
        return numeAngajat;
    }

    public void setNumeAngajat(String numeAngajat) {
        this.numeAngajat = numeAngajat;
    }

    public String getPrenumeAngajat() {
        return prenumeAngajat;
    }

    public void setPrenumeAngajat(String prenumeAngajat) {
        this.prenumeAngajat = prenumeAngajat;
    }

    public String getNumeDistribuitor() {
        return numeDistribuitor;
    }

    public void setNumeDistribuitor(String numeDistribuitor) {
        this.numeDistribuitor = numeDistribuitor;
    }

    public String getCodComanda() {
        return codComanda;
    }

    public void setCodComanda(String codComanda) {
        this.codComanda = codComanda;
    }

    public Comanda(int idComanda,String codComanda, String numeAngajat, String prenumeAngajat,
                   String numeDistribuitor,LocalDate dataComanda, double cost) {
        this.idComanda = idComanda;
        this.codComanda = codComanda;
        this.numeAngajat = numeAngajat;
        this.prenumeAngajat = prenumeAngajat;
        this.numeDistribuitor = numeDistribuitor;
        this.dataComanda = dataComanda;
        this.cost = cost;
    }
}
