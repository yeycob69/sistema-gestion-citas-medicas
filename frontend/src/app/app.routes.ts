import { Routes } from '@angular/router';
import { HomeComponent } from './components/home/home.component';
import { LoginComponent } from './components/login/login.component';
import { authGuard, adminGuard } from './guards/auth.guard';

export const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: '', component: HomeComponent, canActivate: [authGuard] },
  {
    path: 'usuarios',
    canActivate: [authGuard, adminGuard],
    loadComponent: () =>
      import('./pages/usuarios/usuarios.component').then(m => m.UsuariosComponent)
  },
  {
    path: 'especialidades',
    canActivate: [authGuard],
    loadComponent: () =>
      import('./pages/especialidades/especialidades.component').then(m => m.EspecialidadesComponent)
  },
  {
    path: 'citas',
    canActivate: [authGuard],
    loadComponent: () =>
      import('./pages/citas/citas.component').then(m => m.CitasComponent)
  },
  { path: '**', redirectTo: '' }
];
