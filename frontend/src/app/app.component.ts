import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from './services/auth.service';
import { environment } from '../environments/environment';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.scss']
})
export class AppComponent {
  title = 'Bestandsauskunft';
  version = environment.version;

  constructor(public authService: AuthService, private router: Router) { }

  abmelden() {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}
