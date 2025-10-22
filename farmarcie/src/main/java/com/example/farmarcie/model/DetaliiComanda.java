/** Clasa pentru modelul DetaliiComanda
 * @author Popa Mihai
 * @version 30 decembrie 2024
 */

package com.example.farmarcie.model;

public class DetaliiComanda {

    private int idComanda;
    private String codComanda;
    private int idMedicament;
    private String numeMedicament;
    private int idProducator;
    private String numeProducator;
    private int cantitate;
    private double pretUnitar;

    public DetaliiComanda(int idComanda, String codComanda, int idMedicament,
                          String numeMedicament, int idProducator, String numeProducator,
                          int cantitate, double pretUnitar) {
        this.idComanda = idComanda;
        this.codComanda = codComanda;
        this.idMedicament = idMedicament;
        this.numeMedicament = numeMedicament;
        this.idProducator = idProducator;
        this.numeProducator = numeProducator;
        this.cantitate = cantitate;
        this.pretUnitar = pretUnitar;
    }

    public DetaliiComanda(int idComanda, int idMedicament, int idProducator, int cantitate, double pretUnitar) {
        this.idComanda = idComanda;
        this.idMedicament = idMedicament;
        this.idProducator = idProducator;
        this.cantitate = cantitate;
        this.pretUnitar = pretUnitar;
    }

    public DetaliiComanda(String numeMedicament, String numeProducator, int cantitate, double pretUnitar) {
        this.numeMedicament = numeMedicament;
        this.numeProducator = numeProducator;
        this.cantitate = cantitate;
        this.pretUnitar = pretUnitar;
    }

    public int getIdComanda() {
        return idComanda;
    }

    public void setIdComanda(int idComanda) {
        this.idComanda = idComanda;
    }

    public String getCodComanda() {
        return codComanda;
    }

    public void setCodComanda(String codComanda) {
        this.codComanda = codComanda;
    }

    public int getIdMedicament() {
        return idMedicament;
    }

    public void setIdMedicament(int idMedicament) {
        this.idMedicament = idMedicament;
    }

    public String getNumeMedicament() {
        return numeMedicament;
    }

    public void setNumeMedicament(String numeMedicament) {
        this.numeMedicament = numeMedicament;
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

    public int getCantitate() {
        return cantitate;
    }

    public void setCantitate(int cantitate) {
        this.cantitate = cantitate;
    }

    public double getPretUnitar() {
        return pretUnitar;
    }

    public void setPretUnitar(double pretUnitar) {
        this.pretUnitar = pretUnitar;
    }
}
