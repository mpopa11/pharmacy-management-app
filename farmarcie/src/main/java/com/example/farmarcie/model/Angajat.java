/** Clasa pentru modelul Angajat
 * @author Popa Mihai
 * @version 10 Decembrie 2024
 */

package com.example.farmarcie.model;

import com.example.farmarcie.utils.Sex;

import java.time.LocalDate;

public class Angajat {
    private int angajatId;
    private String nume;
    private String prenume;
    private String username;
    private String parola;
    private boolean isAdmin;
    private boolean isActiv;
    private long cnp;
    private Sex sex;
    private String oras;
    private String strada;
    private String numar;
    private String telefon;
    private LocalDate dataNasterii;
    private LocalDate dataAngajarii;
    private int salariu;

    public Angajat() {
    }

    public Angajat(String nume, String prenume, String username, String parola,
                   boolean isAdmin, long cnp, Sex sex, String oras, String strada,
                   String numar, String telefon, LocalDate dataNasterii, int salariu) {
        this.nume = nume;
        this.prenume = prenume;
        this.username = username;
        this.parola = parola;
        this.isAdmin = isAdmin;
        this.isActiv = true;
        this.cnp = cnp;
        this.sex = sex;
        this.oras = oras;
        this.strada = strada;
        this.numar = numar;
        this.telefon = telefon;
        this.dataNasterii = dataNasterii;
        this.dataAngajarii = LocalDate.now();
        this.salariu = salariu;
    }


    public int getAngajatId() {
        return angajatId;
    }

    public void setAngajatId(int angajatId) {
        this.angajatId = angajatId;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getPrenume() {
        return prenume;
    }

    public void setPrenume(String prenume) {
        this.prenume = prenume;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getParola() {
        return parola;
    }

    public void setParola(String parola) {
        this.parola = parola;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }

    public boolean isActiv() {
        return isActiv;
    }

    public void setActiv(boolean activ) {
        isActiv = activ;
    }

    public long getCnp() {
        return cnp;
    }

    public void setCnp(long cnp) {
        this.cnp = cnp;
    }

    public Sex getSex() {
        return sex;
    }

    public void setSex(Sex sex) {
        this.sex = sex;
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

    public String getNumar() {
        return numar;
    }

    public void setNumar(String numar) {
        this.numar = numar;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public LocalDate getDataNasterii() {
        return dataNasterii;
    }

    public void setDataNasterii(LocalDate dataNasterii) {
        this.dataNasterii = dataNasterii;
    }

    public LocalDate getDataAngajarii() {
        return dataAngajarii;
    }

    public void setDataAngajarii(LocalDate dataAngajarii) {
        this.dataAngajarii = dataAngajarii;
    }

    public int getSalariu() {
        return salariu;
    }

    public void setSalariu(int salariu) {
        this.salariu = salariu;
    }
}
