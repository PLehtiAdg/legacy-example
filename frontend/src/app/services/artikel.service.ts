import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Artikel, SuchErgebnis } from '../models/artikel';
import { Bestand } from '../models/bestand';

@Injectable({
  providedIn: 'root'
})
export class ArtikelService {

  // letzte Suche merken, damit sie nach "Zurueck" wieder angezeigt wird
  letzteSuche: { kriterium: string, begriff: string, ab: number } = null;

  constructor(private http: HttpClient) { }

  suche(kriterium: string, begriff: string, ab?: number): Observable<SuchErgebnis> {
    let params = new HttpParams()
      .set('kriterium', kriterium)
      .set('begriff', begriff);
    if (ab) {
      params = params.set('ab', '' + ab);
    }
    return this.http.get<SuchErgebnis>(environment.apiUrl + '/artikel', { params: params });
  }

  getArtikel(pzn: string): Observable<Artikel> {
    return this.http.get<Artikel>(environment.apiUrl + '/artikel/' + pzn);
  }

  getBestand(pzn: string): Observable<Bestand[]> {
    return this.http.get<Bestand[]>(environment.apiUrl + '/artikel/' + pzn + '/bestand');
  }
}
