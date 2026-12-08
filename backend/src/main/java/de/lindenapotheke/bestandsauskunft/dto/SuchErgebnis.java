package de.lindenapotheke.bestandsauskunft.dto;

import de.lindenapotheke.bestandsauskunft.model.Artikel;

import java.util.List;

public class SuchErgebnis {

    private List<Artikel> treffer;
    private long gesamt;

    public SuchErgebnis() {
    }

    public SuchErgebnis(List<Artikel> treffer, long gesamt) {
        this.treffer = treffer;
        this.gesamt = gesamt;
    }

    public List<Artikel> getTreffer() {
        return treffer;
    }

    public void setTreffer(List<Artikel> treffer) {
        this.treffer = treffer;
    }

    public long getGesamt() {
        return gesamt;
    }

    public void setGesamt(long gesamt) {
        this.gesamt = gesamt;
    }
}
