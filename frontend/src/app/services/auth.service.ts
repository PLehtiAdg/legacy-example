import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { tap } from 'rxjs/operators';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  constructor(private http: HttpClient) { }

  login(benutzername: string, passwort: string): Observable<any> {
    return this.http.post<any>(environment.apiUrl + '/login', { benutzername: benutzername, passwort: passwort })
      .pipe(tap(res => {
        localStorage.setItem('token', res.token);
        localStorage.setItem('benutzer', res.name);
      }));
  }

  logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('benutzer');
  }

  getToken(): string {
    return localStorage.getItem('token');
  }

  isLoggedIn(): boolean {
    return this.getToken() != null;
  }

  getBenutzerName(): string {
    return localStorage.getItem('benutzer');
  }
}
