/** Clasa pentru modelul Client
 * @author Popa Mihai
 * @version 10 Decembrie 2024
 */
package com.example.farmarcie.model;

public class Client {
    private int clientId;
    private String codClient;
    private String nume;
    private String prenume;
    private String telefon;
    private String email;
    private double totalCheltuit;
    private float discount;

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public String getCodClient() {
        return codClient;
    }

    public void setCodClient(String codClient) {
        this.codClient = codClient;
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

    public double getTotalCheltuit() {
        return totalCheltuit;
    }

    public void setTotalCheltuit(double totalCheltuit) {
        this.totalCheltuit = totalCheltuit;
    }

    public float getDiscount() {
        return discount;
    }

    public void setDiscount(float discount) {
        this.discount = discount;
    }

    public Client(int clientId, String codClient, String nume, String prenume, String telefon, String email, double totalCheltuit, float discount) {
        this.clientId = clientId;
        this.codClient = codClient;
        this.nume = nume;
        this.prenume = prenume;
        this.telefon = telefon;
        this.email = email;
        this.totalCheltuit = totalCheltuit;
        this.discount = discount;
    }
}
