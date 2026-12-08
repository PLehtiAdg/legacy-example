export interface Artikel {
  id: number;
  pzn: string;
  name: string;
  wirkstoff: string;
  staerke: string;
  darreichungsform: string;
  packungsgroesse: string;
  normgroesse: string;
  hersteller: string;
  abgabestatus: string;
  avp: number;
  kuehlartikel: boolean;
}

export interface SuchErgebnis {
  treffer: Artikel[];
  gesamt: number;
}
