/** Clasa pentru modelul Distribuitor
 * @author Popa Mihai
 * @version 10 Decembrie 2024
 */


package com.example.farmarcie.model;

import org.springframework.data.relational.core.sql.In;

public class Distribuitor {
    private int idDistribuitor;
    private String nume;
    private String telefon;
    private String email;
    private String oras;
    private String strada;
    private Integer numar;

    public int getIdDistribuitor() {
        return idDistribuitor;
    }

    public void setIdDistribuitor(int idDistribuitor) {
        this.idDistribuitor = idDistribuitor;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getOras() {
        return oras;
    }

    public void setOras(String oras) {
        this.oras = oras;
    }

    public String getStrada() {
        return strada;
    }

    public void setStrada(String strada) {
        this.strada = strada;
    }

    public Integer getNumar() {
        return numar;
    }

    public void setNumar(Integer numar) {
        this.numar = numar;
    }

    public Distribuitor(int idDistribuitor, String nume, String telefon, String email, String oras, String strada, Integer numar) {
        this.idDistribuitor = idDistribuitor;
        this.nume = nume;
        this.telefon = telefon;
        this.email = email;
        this.oras = oras;
        this.strada = strada;
        this.numar = numar;
    }
}
