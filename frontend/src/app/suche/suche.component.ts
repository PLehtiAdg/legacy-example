import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import * as _ from 'lodash';
import { ArtikelService } from '../services/artikel.service';
import { Artikel, SuchErgebnis } from '../models/artikel';

@Component({
  selector: 'app-suche',
  templateUrl: './suche.component.html'
})
export class SucheComponent implements OnInit {

  kriterium = 'NAME';
  begriff = '';
  ab: number;
  seitenGroesse = 20;

  ergebnis: SuchErgebnis;
  laedt = false;
  fehler: string;

  constructor(private artikelService: ArtikelService, private router: Router) { }

  ngOnInit() {
    const letzte = this.artikelService.letzteSuche;
    if (letzte) {
      this.kriterium = letzte.kriterium;
      this.begriff = letzte.begriff;
      this.ab = letzte.ab;
      this.laden();
    }
  }

  suchen() {
    this.ab = undefined;
    this.laden();
  }

  weiter() {
    this.ab = (this.ab || 1) + this.seitenGroesse;
    this.laden();
  }

  zurueck() {
    this.ab = this.ab - this.seitenGroesse > 1 ? this.ab - this.seitenGroesse : undefined;
    this.laden();
  }

  laden() {
    if (_.isEmpty(_.trim(this.begriff))) {
      return;
    }
    this.fehler = null;
    this.laedt = true;
    this.artikelService.letzteSuche = { kriterium: this.kriterium, begriff: this.begriff, ab: this.ab };
    this.artikelService.suche(this.kriterium, this.begriff, this.ab).subscribe(
      res => {
        this.ergebnis = res;
        this.laedt = false;
      },
      err => {
        this.fehler = 'Fehler bei der Suche: ' + err.message;
        this.laedt = false;
      }
    );
  }

  get anzeigeVon(): number {
    return this.ab || 1;
  }

  get anzeigeBis(): number {
    return this.anzeigeVon + this.ergebnis.treffer.length - 1;
  }

  get weiterMoeglich(): boolean {
    return this.ergebnis && this.ergebnis.treffer.length === this.seitenGroesse;
  }

  details(artikel: Artikel) {
    this.router.navigate(['/artikel', artikel.pzn]);
  }
}
