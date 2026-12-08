package de.lindenapotheke.bestandsauskunft.dto;

import de.lindenapotheke.bestandsauskunft.model.Bestand;
import de.lindenapotheke.bestandsauskunft.model.Filiale;

import java.time.LocalDateTime;

public class BestandDto {

    private Integer filialNr;
    private String filiale;
    private String strasse;
    private String plz;
    private String ort;
    private String telefon;
    private Integer menge;
    private Integer reserviert;
    private LocalDateTime aktualisiert;

    public static BestandDto from(Bestand b) {
        BestandDto dto = new BestandDto();
        Filiale f = b.getFiliale();
        dto.setFilialNr(f.getFilialNr());
        dto.setFiliale(f.getName());
        dto.setStrasse(f.getStrasse());
        dto.setPlz(f.getPlz());
        dto.setOrt(f.getOrt());
        dto.setTelefon(f.getTelefon());
        dto.setMenge(b.getMenge());
        dto.setReserviert(b.getReserviert());
        dto.setAktualisiert(b.getAktualisiert());
        return dto;
    }

    public Integer getFilialNr() {
        return filialNr;
    }

    public void setFilialNr(Integer filialNr) {
        this.filialNr = filialNr;
    }

    public String getFiliale() {
        return filiale;
    }

    public void setFiliale(String filiale) {
        this.filiale = filiale;
    }

    public String getStrasse() {
        return strasse;
    }

    public void setStrasse(String strasse) {
        this.strasse = strasse;
    }

    public String getPlz() {
        return plz;
    }

    public void setPlz(String plz) {
        this.plz = plz;
    }

    public String getOrt() {
        return ort;
    }

    public void setOrt(String ort) {
        this.ort = ort;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public Integer getMenge() {
        return menge;
    }

    public void setMenge(Integer menge) {
        this.menge = menge;
    }

    public Integer getReserviert() {
        return reserviert;
    }

    public void setReserviert(Integer reserviert) {
        this.reserviert = reserviert;
    }

    public LocalDateTime getAktualisiert() {
        return aktualisiert;
    }

    public void setAktualisiert(LocalDateTime aktualisiert) {
        this.aktualisiert = aktualisiert;
    }
}
