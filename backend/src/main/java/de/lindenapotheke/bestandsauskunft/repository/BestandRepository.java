package de.lindenapotheke.bestandsauskunft.repository;

import de.lindenapotheke.bestandsauskunft.model.Bestand;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface BestandRepository extends JpaRepository<Bestand, Long> {

    List<Bestand> findByArtikelPznOrderByFilialeFilialNr(String pzn);

    List<Bestand> findByArtikelPznIn(Collection<String> pzns);

}
