import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';

export interface AuthResponse {
  token: string;
  username: string;
  rol: string;
  emitidoEn: string;
  expiraEn: string;
}

@Injectable({ providedIn: 'root' })
export class AuthService {
  private apiUrl = 'http://localhost:8080/api/auth';

  constructor(private http: HttpClient) {}

  login(username: string, password: string): Observable<AuthResponse> {
    return this.http.post<AuthResponse>(`${this.apiUrl}/login`, { username, password }).pipe(
      tap((res) => {
        localStorage.setItem('token', res.token);
        localStorage.setItem('username', res.username);
        localStorage.setItem('rol', res.rol);
      })
    );
  }

  estaAutenticado(): boolean {
    return !!localStorage.getItem('token');
  }

  esAdmin(): boolean {
    return (localStorage.getItem('rol') || '').toUpperCase() === 'ADMIN';
  }

  getUsername(): string | null {
    return localStorage.getItem('username');
  }

  getRol(): string {
    return (localStorage.getItem('rol') || '').toUpperCase();
  }

  getEtiquetaRol(): string {
    return this.esAdmin() ? 'Administrador' : 'Recepcionista';
  }

  cerrarSesion(): void {
    localStorage.removeItem('token');
    localStorage.removeItem('username');
    localStorage.removeItem('rol');
  }
}
