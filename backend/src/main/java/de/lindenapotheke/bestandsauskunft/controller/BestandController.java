package de.lindenapotheke.bestandsauskunft.controller;

import de.lindenapotheke.bestandsauskunft.dto.BestandDto;
import de.lindenapotheke.bestandsauskunft.model.Bestand;
import de.lindenapotheke.bestandsauskunft.repository.BestandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@RestController
@RequestMapping("/api/bestand")
public class BestandController {

    @Autowired
    private BestandRepository bestandRepository;

    /**
     * Bestaende fuer mehrere Artikel auf einmal, gruppiert nach PZN.
     * Aufruf z.B. /api/bestand?pzn=12345678&pzn=23456789
     */
    @GetMapping
    public Map<String, List<BestandDto>> bestaende(@RequestParam("pzn") List<String> pzns) {
        Map<String, List<BestandDto>> result = new TreeMap<>();
        for (String pzn : pzns) {
            result.put(pzn, new ArrayList<>());
        }
        for (Bestand b : bestandRepository.findByArtikelPznIn(pzns)) {
            result.get(b.getArtikel().getPzn()).add(BestandDto.from(b));
        }
        return result;
    }
}
