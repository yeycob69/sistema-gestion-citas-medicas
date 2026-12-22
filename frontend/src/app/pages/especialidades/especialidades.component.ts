import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { EspecialidadService } from '../../services/especialidad.service';
import { Especialidad } from '../../models/especialidad.model';

@Component({
  selector: 'app-especialidades',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './especialidades.component.html'
})
export class EspecialidadesComponent implements OnInit {
  lista: Especialidad[] = [];
  nueva: Especialidad = { nombre: '', descripcion: '' };
  error = '';

  constructor(private service: EspecialidadService, private cdr: ChangeDetectorRef) {}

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
    this.service.guardar(this.nueva).subscribe({
      next: () => {
        this.cargar();
        this.nueva = { nombre: '', descripcion: '' };
      },
      error: (err) => {
        this.error = err.error?.mensaje || 'Error al guardar especialidad';
      }
    });
  }

  borrar(id?: number): void {
    if (id) {
      this.service.eliminar(id).subscribe(() => this.cargar());
    }
  }
}
