package de.lindenapotheke.bestandsauskunft.controller;

import de.lindenapotheke.bestandsauskunft.dto.BestandDto;
import de.lindenapotheke.bestandsauskunft.dto.SuchErgebnis;
import de.lindenapotheke.bestandsauskunft.dto.Suchkriterium;
import de.lindenapotheke.bestandsauskunft.model.Artikel;
import de.lindenapotheke.bestandsauskunft.repository.ArtikelRepository;
import de.lindenapotheke.bestandsauskunft.repository.BestandRepository;
import de.lindenapotheke.bestandsauskunft.service.ArtikelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/artikel")
public class ArtikelController {

    @Autowired
    private ArtikelService artikelService;

    @Autowired
    private ArtikelRepository artikelRepository;

    @Autowired
    private BestandRepository bestandRepository;

    @GetMapping
    public SuchErgebnis suche(@RequestParam(defaultValue = "NAME") Suchkriterium kriterium,
                              @RequestParam String begriff,
                              @RequestParam(defaultValue = "0") int ab,
                              @RequestParam(defaultValue = "20") int anzahl) {
        return artikelService.suche(kriterium, begriff, ab, anzahl);
    }

    @GetMapping("/{pzn}")
    public ResponseEntity<Artikel> artikel(@PathVariable String pzn) {
        Artikel artikel = artikelRepository.findByPzn(pzn);
        if (artikel == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(artikel);
    }

    @GetMapping("/{pzn}/bestand")
    public List<BestandDto> bestand(@PathVariable String pzn) {
        return bestandRepository.findByArtikelPznOrderByFilialeFilialNr(pzn).stream()
                .map(BestandDto::from)
                .collect(Collectors.toList());
    }
}
