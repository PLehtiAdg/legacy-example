package de.lindenapotheke.bestandsauskunft.repository;

import de.lindenapotheke.bestandsauskunft.model.Benutzer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BenutzerRepository extends JpaRepository<Benutzer, Long> {

    Benutzer findByBenutzername(String benutzername);

}
