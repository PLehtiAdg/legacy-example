package de.lindenapotheke.bestandsauskunft.model;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "bestand")
public class Bestand {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artikel_id")
    private Artikel artikel;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "filiale_id")
    private Filiale filiale;

    private Integer menge;
    private Integer reserviert;
    private LocalDateTime aktualisiert;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Artikel getArtikel() {
        return artikel;
    }

    public void setArtikel(Artikel artikel) {
        this.artikel = artikel;
    }

    public Filiale getFiliale() {
        return filiale;
    }

    public void setFiliale(Filiale filiale) {
        this.filiale = filiale;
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
