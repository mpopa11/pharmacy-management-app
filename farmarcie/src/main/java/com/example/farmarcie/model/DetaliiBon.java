/** Clasa pentru modelul DetaliiBon
 * @author Popa Mihai
 * @version 30 decembrie 2024
 */


package com.example.farmarcie.model;

public class DetaliiBon {
    private int idBon;
    private String codBon;
    private int idMedicament;
    private String numeMedicament;
    private int cantitate;
    private double pretUnitar;

    public DetaliiBon(int idBon, String codBon, int idMedicament, String numeMedicament, int cantitate, double pretUnitar) {
        this.idBon = idBon;
        this.codBon = codBon;
        this.idMedicament = idMedicament;
        this.numeMedicament = numeMedicament;
        this.cantitate = cantitate;
        this.pretUnitar = pretUnitar;
    }

    public DetaliiBon(int idBon, int idMedicament, int cantitate, double pretUnitar) {
        this.idBon = idBon;
        this.idMedicament = idMedicament;
        this.cantitate = cantitate;
        this.pretUnitar = pretUnitar;
    }

    public DetaliiBon(String codBon, String numeMedicament, int cantitate, double pretUnitar) {
        this.codBon = codBon;
        this.numeMedicament = numeMedicament;
        this.cantitate = cantitate;
        this.pretUnitar = pretUnitar;
    }

    public int getIdBon() {
        return idBon;
    }

    public void setIdBon(int idBon) {
        this.idBon = idBon;
    }

    public String getCodBon() {
        return codBon;
    }

    public void setCodBon(String codBon) {
        this.codBon = codBon;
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

    @Override
    public String toString() {
        return "DetaliiBon{" +
                "idBon=" + idBon +
                ", idMedicament=" + idMedicament +
                ", cantitate=" + cantitate +
                ", pretUnitar=" + pretUnitar +
                '}';
    }

}
