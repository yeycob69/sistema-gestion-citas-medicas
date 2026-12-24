import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { UsuarioService } from '../../services/usuario.service';
import { AuthService } from '../../services/auth.service';
import { Usuario } from '../../models/usuario.model';

@Component({
  selector: 'app-usuarios',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './usuarios.component.html'
})
export class UsuariosComponent implements OnInit {
  lista: Usuario[] = [];
  nuevo: Usuario = { username: '', password: '', rol: 'RECEPCION' };
  error = '';
  exito = '';

  constructor(
    private service: UsuarioService,
    public auth: AuthService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.cargar();
  }

  esProtegido(u: Usuario): boolean {
    const actual = (this.auth.getUsername() || '').toLowerCase();
    return u.username.toLowerCase() === 'admin' || u.username.toLowerCase() === actual;
  }

  etiquetaRol(rol: string): string {
    return rol.toUpperCase() === 'ADMIN' ? 'ADMINISTRADOR' : 'RECEPCIONISTA';
  }

  cargar(): void {
    this.service.listar().subscribe({
      next: (data) => {
        this.lista = data;
        this.cdr.detectChanges();
      },
      error: (err) => {
        this.error = err.error?.mensaje || 'No tiene permisos para consultar usuarios.';
      }
    });
  }

  registrar(): void {
    this.error = '';
    this.exito = '';
    this.service.guardar(this.nuevo).subscribe({
      next: (creado) => {
        this.exito = `Usuario "${creado.username}" registrado y guardado en la base de datos.`;
        this.cargar();
        this.nuevo = { username: '', password: '', rol: 'RECEPCION' };
      },
      error: (err) => {
        this.error = err.error?.mensaje || 'Error al registrar usuario';
      }
    });
  }

  borrar(u: Usuario): void {
    if (!u.id || this.esProtegido(u)) {
      return;
    }
    this.error = '';
    this.exito = '';
    this.service.eliminar(u.id).subscribe({
      next: () => {
        this.exito = `Usuario "${u.username}" eliminado correctamente.`;
        this.cargar();
      },
      error: (err) => {
        this.error = err.error?.mensaje || 'No se pudo eliminar el usuario';
      }
    });
  }
}
