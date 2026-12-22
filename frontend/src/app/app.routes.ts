import { Routes } from '@angular/router';
import { HomeComponent } from './components/home/home.component';
import { LoginComponent } from './components/login/login.component';

export const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'login', component: LoginComponent },
  {
    path: 'usuarios',
    loadComponent: () =>
      import('./pages/usuarios/usuarios.component').then(m => m.UsuariosComponent)
  },
  {
    path: 'especialidades',
    loadComponent: () =>
      import('./pages/especialidades/especialidades.component').then(m => m.EspecialidadesComponent)
  },
  {
    path: 'citas',
    loadComponent: () =>
      import('./pages/citas/citas.component').then(m => m.CitasComponent)
  },
  { path: '**', redirectTo: '' }
];
