import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CitaService } from '../../services/cita.service';
import { EspecialidadService } from '../../services/especialidad.service';
import { CitaMedica } from '../../models/cita.model';
import { Especialidad } from '../../models/especialidad.model';

@Component({
  selector: 'app-citas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './citas.component.html'
})
export class CitasComponent implements OnInit {
  lista: CitaMedica[] = [];
  especialidades: Especialidad[] = [];
  especialidadIdSeleccionada: number | null = null;
  error = '';

  nueva: CitaMedica = {
    paciente: '',
    medico: '',
    fecha: '',
    hora: '',
    motivo: '',
    especialidad: {}
  };

  constructor(
    private citaService: CitaService,
    private especialidadService: EspecialidadService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.cargarEspecialidades();
    this.cargarCitas();
  }

  cargarEspecialidades(): void {
    this.especialidadService.listar().subscribe({
      next: (data) => {
        this.especialidades = data;
        if (data.length > 0 && !this.especialidadIdSeleccionada) {
          this.especialidadIdSeleccionada = data[0].id ?? null;
        }
        this.cdr.detectChanges();
      }
    });
  }

  cargarCitas(): void {
    this.citaService.listar().subscribe({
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
    if (!this.especialidadIdSeleccionada) {
      this.error = 'Seleccione una especialidad médica.';
      return;
    }

    const payload: CitaMedica = {
      ...this.nueva,
      especialidad: { id: Number(this.especialidadIdSeleccionada) }
    };

    this.citaService.guardar(payload).subscribe({
      next: () => {
        this.cargarCitas();
        this.nueva = { paciente: '', medico: '', fecha: '', hora: '', motivo: '', especialidad: {} };
      },
      error: (err) => {
        this.error = err.error?.mensaje || 'No se pudo registrar la cita médica';
      }
    });
  }

  actualizarEstado(id: number | undefined, estado: string): void {
    if (id) {
      this.citaService.cambiarEstado(id, estado).subscribe(() => this.cargarCitas());
    }
  }

  borrar(id?: number): void {
    if (id) {
      this.citaService.eliminar(id).subscribe(() => this.cargarCitas());
    }
  }
}
