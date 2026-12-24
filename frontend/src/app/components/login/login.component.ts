import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login.component.html'
})
export class LoginComponent implements OnInit {
  username = '';
  password = '';
  mensajeError = '';

  constructor(private authService: AuthService, private router: Router) {}

  ngOnInit(): void {
    if (this.authService.estaAutenticado()) {
      this.router.navigate(['/']);
    }
  }

  ingresar(): void {
    this.mensajeError = '';
    if (!this.username.trim() || !this.password.trim()) {
      this.mensajeError = 'Ingrese su usuario y contraseña.';
      return;
    }

    this.authService.login(this.username.trim(), this.password).subscribe({
      next: () => this.router.navigate(['/']),
      error: (err) => {
        this.mensajeError = err.error?.mensaje || 'Credenciales incorrectas. Verifique sus datos.';
      }
    });
  }
}
