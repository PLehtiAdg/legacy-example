package de.lindenapotheke.bestandsauskunft.model;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;

/**
 * Artikelstammdaten.
 *
 * @author mkoch
 */
@Entity
@Table(name = "artikel")
public class Artikel {

    @Id
    private Long id;

    private String pzn;
    private String name;
    private String wirkstoff;
    private String staerke;
    private String darreichungsform;
    private String packungsgroesse;
    private String normgroesse;
    private String hersteller;

    @Enumerated(EnumType.STRING)
    private Abgabestatus abgabestatus;

    private BigDecimal avp;
    private Boolean kuehlartikel;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPzn() {
        return pzn;
    }

    public void setPzn(String pzn) {
        this.pzn = pzn;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getWirkstoff() {
        return wirkstoff;
    }

    public void setWirkstoff(String wirkstoff) {
        this.wirkstoff = wirkstoff;
    }

    public String getStaerke() {
        return staerke;
    }

    public void setStaerke(String staerke) {
        this.staerke = staerke;
    }

    public String getDarreichungsform() {
        return darreichungsform;
    }

    public void setDarreichungsform(String darreichungsform) {
        this.darreichungsform = darreichungsform;
    }

    public String getPackungsgroesse() {
        return packungsgroesse;
    }

    public void setPackungsgroesse(String packungsgroesse) {
        this.packungsgroesse = packungsgroesse;
    }

    public String getNormgroesse() {
        return normgroesse;
    }

    public void setNormgroesse(String normgroesse) {
        this.normgroesse = normgroesse;
    }

    public String getHersteller() {
        return hersteller;
    }

    public void setHersteller(String hersteller) {
        this.hersteller = hersteller;
    }

    public Abgabestatus getAbgabestatus() {
        return abgabestatus;
    }

    public void setAbgabestatus(Abgabestatus abgabestatus) {
        this.abgabestatus = abgabestatus;
    }

    public BigDecimal getAvp() {
        return avp;
    }

    public void setAvp(BigDecimal avp) {
        this.avp = avp;
    }

    public Boolean getKuehlartikel() {
        return kuehlartikel;
    }

    public void setKuehlartikel(Boolean kuehlartikel) {
        this.kuehlartikel = kuehlartikel;
    }
}
