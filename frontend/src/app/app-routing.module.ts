import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LoginComponent } from './login/login.component';
import { SucheComponent } from './suche/suche.component';
import { ArtikelDetailComponent } from './artikel-detail/artikel-detail.component';
import { BestandComponent } from './bestand/bestand.component';
import { AuthGuard } from './services/auth.guard';

const routes: Routes = [
  { path: '', redirectTo: 'suche', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'suche', component: SucheComponent, canActivate: [AuthGuard] },
  { path: 'artikel/:pzn', component: ArtikelDetailComponent, canActivate: [AuthGuard] },
  { path: 'artikel/:pzn/bestand', component: BestandComponent, canActivate: [AuthGuard] },
  { path: '**', redirectTo: 'suche' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes, { useHash: true })],
  exports: [RouterModule]
})
export class AppRoutingModule { }
