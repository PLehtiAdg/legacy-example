import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../services/auth.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html'
})
export class LoginComponent {

  benutzername = '';
  passwort = '';
  fehler: string;

  constructor(private authService: AuthService, private router: Router) { }

  anmelden() {
    this.fehler = null;
    this.authService.login(this.benutzername, this.passwort).subscribe(
      () => this.router.navigate(['/suche']),
      err => this.fehler = 'Anmeldung fehlgeschlagen: ' + (err.error || err.message)
    );
  }
}
