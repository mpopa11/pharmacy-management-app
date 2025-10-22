/** Clasa pentru modelul Stoc
 * @author Popa Mihai
 * @version 10 Decembrie 2024
 */

package com.example.farmarcie.model;

import java.time.LocalDate;

public class Stoc {
    private int idStoc;
    private int idMedicament;
    private String numeMedicament;
    private int idDistribuitor;
    private String numeDistribuitor;
    private int cantitate;
    private LocalDate lot;
    private LocalDate dataExpirare;

    public int getIdStoc() {
        return idStoc;
    }

    public void setIdStoc(int idStoc) {
        this.idStoc = idStoc;
    }

    public int getIdMedicament() {
        return idMedicament;
    }

    public void setIdMedicament(int idMedicament) {
        this.idMedicament = idMedicament;
    }

    public int getIdDistribuitor() {
        return idDistribuitor;
    }

    public void setIdDistribuitor(int idDistribuitor) {
        this.idDistribuitor = idDistribuitor;
    }

    public int getCantitate() {
        return cantitate;
    }

    public void setCantitate(int cantitate) {
        this.cantitate = cantitate;
    }

    public LocalDate getLot() {
        return lot;
    }

    public void setLot(LocalDate lot) {
        this.lot = lot;
    }

    public LocalDate getDataExpirare() {
        return dataExpirare;
    }

    public void setDataExpirare(LocalDate dataExpirare) {
        this.dataExpirare = dataExpirare;
    }

    public String getNumeMedicament() {
        return numeMedicament;
    }

    public void setNumeMedicament(String numeMedicament) {
        this.numeMedicament = numeMedicament;
    }

    public String getNumeDistribuitor() {
        return numeDistribuitor;
    }

    public void setNumeDistribuitor(String numeDistribuitor) {
        this.numeDistribuitor = numeDistribuitor;
    }

    public Stoc(int idStoc, int idMedicament, String numeMedicament,
                int idDistribuitor, String numeDistribuitor, int cantitate,
                LocalDate lot, LocalDate dataExpirare) {
        this.idStoc = idStoc;
        this.idMedicament = idMedicament;
        this.numeMedicament = numeMedicament;
        this.idDistribuitor = idDistribuitor;
        this.numeDistribuitor = numeDistribuitor;
        this.cantitate = cantitate;
        this.lot = lot;
        this.dataExpirare = dataExpirare;
    }

    public Stoc(String numeMedicament, String numeDistribuitor, int cantitate, LocalDate lot, LocalDate dataExpirare) {
        this.numeMedicament = numeMedicament;
        this.numeDistribuitor = numeDistribuitor;
        this.cantitate = cantitate;
        this.lot = lot;
        this.dataExpirare = dataExpirare;
    }

}
