import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ArtikelService } from '../services/artikel.service';
import { Artikel } from '../models/artikel';

@Component({
  selector: 'app-artikel-detail',
  templateUrl: './artikel-detail.component.html'
})
export class ArtikelDetailComponent implements OnInit {

  artikel: Artikel;
  fehler: string;

  constructor(private route: ActivatedRoute, private router: Router, private artikelService: ArtikelService) { }

  ngOnInit() {
    const pzn = this.route.snapshot.paramMap.get('pzn');
    this.artikelService.getArtikel(pzn).subscribe(
      a => this.artikel = a,
      err => this.fehler = 'Fehler beim Laden: ' + err.message
    );
  }

  abgabeText(status: string): string {
    switch (status) {
      case 'RX': return 'verschreibungspflichtig';
      case 'APO': return 'apothekenpflichtig';
      case 'FREI': return 'freiverkäuflich';
      default: return status;
    }
  }

  bestandAnzeigen() {
    this.router.navigate(['/artikel', this.artikel.pzn, 'bestand']);
  }

  zurueck() {
    this.router.navigate(['/suche']);
  }
}
