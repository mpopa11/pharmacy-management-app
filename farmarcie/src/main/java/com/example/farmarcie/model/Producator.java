/** Clasa pentru modelul Producator
 * @author Popa Mihai
 * @version 10 Decembrie 2024
 */


package com.example.farmarcie.model;

public class Producator {
    private int idProducator;
    private String nume;
    private String telefon;
    private String email;
    private String tara;
    private String oras;
    private String strada;
    private Integer numar;


    public int getIdProducator() {
        return idProducator;
    }

    public void setIdProducator(int idProducator) {
        this.idProducator = idProducator;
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

    public String getTara() {
        return tara;
    }

    public void setTara(String tara) {
        this.tara = tara;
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

    public Producator(int idProducator, String nume, String telefon, String email,
                      String tara, String oras, String strada, Integer numar) {
        this.idProducator = idProducator;
        this.nume = nume;
        this.telefon = telefon;
        this.email = email;
        this.tara = tara;
        this.oras = oras;
        this.strada = strada;
        this.numar = numar;
    }
}
