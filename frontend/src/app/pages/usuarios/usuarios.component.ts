import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { UsuarioService } from '../../services/usuario.service';
import { Usuario } from '../../models/usuario.model';

@Component({
  selector: 'app-usuarios',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './usuarios.component.html'
})
export class UsuariosComponent implements OnInit {
  lista: Usuario[] = [];
  nuevo: Usuario = { username: '', password: '', rol: 'USER' };
  error = '';

  constructor(private service: UsuarioService, private cdr: ChangeDetectorRef) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar(): void {
    this.service.listar().subscribe({
      next: (data) => {
        this.lista = data;
        this.cdr.detectChanges();
      },
      error: () => {
        this.error = 'No se pudo conectar con el servidor backend (puerto 8080).';
      }
    });
  }

  registrar(): void {
    this.error = '';
    this.service.guardar(this.nuevo).subscribe({
      next: () => {
        this.cargar();
        this.nuevo = { username: '', password: '', rol: 'USER' };
      },
      error: (err) => {
        this.error = err.error?.mensaje || 'Error al registrar usuario';
      }
    });
  }

  borrar(id?: number): void {
    if (id) {
      this.service.eliminar(id).subscribe(() => this.cargar());
    }
  }
}
