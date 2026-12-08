package de.lindenapotheke.bestandsauskunft.service;

import de.lindenapotheke.bestandsauskunft.dto.SuchErgebnis;
import de.lindenapotheke.bestandsauskunft.dto.Suchkriterium;
import de.lindenapotheke.bestandsauskunft.model.Artikel;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.Collections;
import java.util.List;

@Service
public class ArtikelService {

    private static final Logger LOG = LoggerFactory.getLogger(ArtikelService.class);

    @PersistenceContext
    private EntityManager em;

    public SuchErgebnis suche(Suchkriterium kriterium, String begriff, int ab, int anzahl) {
        if (StringUtils.isBlank(begriff)) {
            return new SuchErgebnis(Collections.<Artikel>emptyList(), 0);
        }
        begriff = begriff.trim();

        String bedingung;
        String wert;
        switch (kriterium) {
            case PZN:
                bedingung = "a.pzn like :begriff";
                wert = begriff + "%";
                break;
            case WIRKSTOFF:
                bedingung = "a.wirkstoff like :begriff";
                wert = "%" + begriff + "%";
                break;
            case HERSTELLER:
                bedingung = "a.hersteller like :begriff";
                wert = "%" + begriff + "%";
                break;
            case NAME:
            default:
                bedingung = "lower(a.name) like :begriff";
                wert = "%" + begriff.toLowerCase() + "%";
                break;
        }

        LOG.debug("Artikelsuche: {} = '{}', ab {}, anzahl {}", kriterium, begriff, ab, anzahl);

        Long gesamt = em.createQuery("select count(a) from Artikel a where " + bedingung, Long.class)
                .setParameter("begriff", wert)
                .getSingleResult();

        TypedQuery<Artikel> query = em.createQuery(
                "select a from Artikel a where " + bedingung + " order by a.name, a.id", Artikel.class);
        query.setParameter("begriff", wert);
        query.setFirstResult(ab);
        query.setMaxResults(anzahl);
        List<Artikel> treffer = query.getResultList();

        return new SuchErgebnis(treffer, gesamt);
    }
}
