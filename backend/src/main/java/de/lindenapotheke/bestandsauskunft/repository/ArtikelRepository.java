package de.lindenapotheke.bestandsauskunft.repository;

import de.lindenapotheke.bestandsauskunft.model.Artikel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtikelRepository extends JpaRepository<Artikel, Long> {

    Artikel findByPzn(String pzn);

}
