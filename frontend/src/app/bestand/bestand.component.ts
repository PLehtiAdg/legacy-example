import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import * as moment from 'moment';
import { ArtikelService } from '../services/artikel.service';
import { Artikel } from '../models/artikel';
import { Bestand } from '../models/bestand';

@Component({
  selector: 'app-bestand',
  templateUrl: './bestand.component.html'
})
export class BestandComponent implements OnInit {

  pzn: string;
  artikel: Artikel;
  bestaende: Bestand[];
  fehler: string;

  constructor(private route: ActivatedRoute, private router: Router, private artikelService: ArtikelService) { }

  ngOnInit() {
    this.pzn = this.route.snapshot.paramMap.get('pzn');
    this.artikelService.getArtikel(this.pzn).subscribe(a => this.artikel = a);
    this.artikelService.getBestand(this.pzn).subscribe(
      b => this.bestaende = b,
      err => this.fehler = 'Fehler beim Laden: ' + err.message
    );
  }

  formatDatum(datum: string): string {
    return moment(datum).format('DD.MM.YYYY HH:mm');
  }

  zurueck() {
    this.router.navigate(['/artikel', this.pzn]);
  }
}
