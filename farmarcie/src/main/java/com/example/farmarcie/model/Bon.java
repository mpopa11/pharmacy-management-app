/** Clasa pentru modelul Bon
 * @author Popa Mihai
 * @version 10 Decembrie 2024
 */
package com.example.farmarcie.model;

import org.springframework.data.relational.core.sql.In;

import java.time.LocalDate;

public class Bon {
    private int bonId;
    private String codBon;
    private int angajatId;
    private String numeAngajat;
    private String prenumeAngajat;
    private Integer clientId;
    private String codClient;
    private LocalDate dataBon;
    private double valoare;

    public Bon (String codBon, String numeAngajat, String prenumeAngajat,
                String codClient, LocalDate dataBon, double valoare) {
        this.codBon = codBon;
        this.numeAngajat = numeAngajat;
        this.prenumeAngajat = prenumeAngajat;
        this.codClient = codClient;
        this.dataBon = dataBon;
        this.valoare = valoare;
    }

    public Bon(int angajatId, Integer clientId, LocalDate dataBon, double valoare) {
        this.angajatId = angajatId;
        this.clientId = clientId;
        this.dataBon = dataBon;
        this.valoare = valoare;
    }

    @Override
    public String toString() {
        return "Bon{" +
                "angajatId=" + angajatId +
                ", clientId=" + clientId +
                ", dataBon=" + dataBon +
                ", valoare=" + valoare +
                '}';
    }


    public int getBonId() {
        return bonId;
    }

    public void setBonId(int bonId) {
        this.bonId = bonId;
    }

    public int getAngajatId() {
        return angajatId;
    }

    public void setAngajatId(int angajatId) {
        this.angajatId = angajatId;
    }

    public Integer getClientId() {
        return clientId;
    }

    public void setClientId(Integer clientId) {
        this.clientId = clientId;
    }

    public LocalDate getDataBon() {
        return dataBon;
    }

    public void setDataBon(LocalDate dataBon) {
        this.dataBon = dataBon;
    }

    public double getValoare() {
        return valoare;
    }

    public void setValoare(double valoare) {
        this.valoare = valoare;
    }

    public String getCodBon() {
        return codBon;
    }

    public void setCodBon(String codBon) {
        this.codBon = codBon;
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

    public String getCodClient() {
        return codClient;
    }

    public void setCodClient(String codClient) {
        this.codClient = codClient;
    }
}
